package com.site.portfolio.product;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.site.portfolio.review.ReviewForm;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController 
{
    private final ProductService productService;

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

    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute("productForm") ProductForm productForm, BindingResult bindingResult)
    {
        if(bindingResult.hasErrors())
        {
            return "product_form";
        }
        this.productService.create(productForm.getName(), productForm.getPrice(), productForm.getDescription());
        return "redirect:/product/list";
    }

}
