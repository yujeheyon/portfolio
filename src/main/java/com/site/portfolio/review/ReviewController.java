package com.site.portfolio.review;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.site.portfolio.product.Product;
import com.site.portfolio.product.ProductService;
import com.site.portfolio.user.ProductUser;
import com.site.portfolio.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController 
{
    private final ReviewService reviewService;
    private final ProductService productService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping(value = "/create/{id}")
    public String createReview(Model model, @PathVariable Integer id, @Valid ReviewForm reviewForm, BindingResult bindingResult, Principal principal)
    {
        Product product = this.productService.getProduct(id);
        ProductUser productUser = this.userService.getUser(principal.getName());
        if(bindingResult.hasErrors())
        {
            model.addAttribute("product", product);
            return "product_detail";
        }
        this.reviewService.create(product, reviewForm.getContent(), productUser);
        return String.format("redirect:/product/detail/%s", id);
    }
}
