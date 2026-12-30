package com.site.portfolio.product;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.site.portfolio.review.ReviewForm;
import com.site.portfolio.user.ProductUser;
import com.site.portfolio.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController 
{
    private final ProductService productService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String createForm(@ModelAttribute("productForm") ProductForm productForm)
    {
        return "product_form";
    }

    @GetMapping("/list")
    public String list(Model model, @RequestParam(value = "page", defaultValue = "0") int page)
    {
        Page<Product> paging = this.productService.getList(page);
        model.addAttribute("paging", paging);
        return "product_list";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id, ReviewForm reviewForm)
    {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("productForm") ProductForm productForm, BindingResult bindingResult, Principal principal)
    {
        if(bindingResult.hasErrors())
        {
            return "product_form";
        }
        ProductUser productUser = this.userService.getUser(principal.getName());
        this.productService.create(productForm.getName(), productForm.getPrice(), productForm.getDescription(), productUser);
        return "redirect:/product/list";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String productModify(ProductForm productForm, @PathVariable("id") Integer id, Principal principal)
    {
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        productForm.setName(product.getName());
        productForm.setPrice(product.getPrice());
        productForm.setDescription(product.getDescription());
        return "product_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String productModify(@Valid ProductForm productForm, BindingResult bindingResult, Principal principal, @PathVariable("id") Integer id)
    {
        if(bindingResult.hasErrors())
        {
            return "product_form";
        }
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        this.productService.modify(product, productForm.getName(), id, productForm.getDescription());
        return String.format("redirect:/product/detail/%s", id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String productDelete(@PathVariable("id") Integer id, Principal principal)
    {
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제권한이 없습니다.");
        }
        this.productService.delete(product);
        return "redirect:/";
    }
}
