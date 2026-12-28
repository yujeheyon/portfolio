package com.site.portfolio.review;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.site.portfolio.product.Product;
import com.site.portfolio.product.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController 
{
    private final ReviewService reviewService;
    private final ProductService productService;

    @PostMapping(value = "/create/{id}")
    public String createReview(Model model, @PathVariable Integer id, @Valid ReviewForm reviewForm, BindingResult bindingResult)
    {
        Product product = this.productService.getProduct(id);
        if(bindingResult.hasErrors())
        {
            model.addAttribute("product", product);
            return "product_detail";
        }
        this.reviewService.create(product, reviewForm.getContent());
        return String.format("redirect:/product/detail/%s", id);
    }
}
