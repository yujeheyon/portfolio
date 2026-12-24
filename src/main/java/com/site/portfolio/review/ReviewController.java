package com.site.portfolio.review;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.site.portfolio.product.Product;
import com.site.portfolio.product.ProductService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController 
{
    private final ReviewService reviewService;
    private final ProductService productService;

    @PostMapping(value = "/create/{id}")
    public String createReview(Model model, @PathVariable Integer id, @RequestParam String content)
    {
        Product product = this.productService.getProduct(id);
        this.reviewService.create(product, content);
        return String.format("redirect:/product/detail/%s", id);
    }
}
