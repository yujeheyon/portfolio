package com.site.portfolio.product;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@RequestMapping("/product")
@RequiredArgsConstructor
@Controller
public class ProductController 
{
    private final ProductService productService;

    @GetMapping("/create")
    public String createForm(Model model)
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
    public String detail(Model model, @PathVariable("id") Integer id)
    {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @PostMapping("/create")
    public String createProduct(Model model, String name, Integer price, String description)
    {
        this.productService.create(name, price, description);
        return "redirect:/product/list";
    }

}
