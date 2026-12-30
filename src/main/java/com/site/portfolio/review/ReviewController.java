package com.site.portfolio.review;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import com.site.portfolio.product.Product;
import com.site.portfolio.product.ProductForm;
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

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String reviewModify(ReviewForm reviewForm, @PathVariable("id") Integer id, Principal principal)
    {
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        reviewForm.setContent(review.getContent());
        return "review_form";
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String reviewModify(@Valid ReviewForm reviewForm, BindingResult bindingResult, @PathVariable("id") Integer id, Principal principal)
    {
        if(bindingResult.hasErrors())
        {
            return "review_form";
        }
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정권한이 없습니다.");
        }
        this.reviewService.modify(review, reviewForm.getContent());
        return String.format("redirect:/product/detail/%s", review.getProduct().getId());
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String reviewDelete(@PathVariable("id") Integer id, Principal principal)
    {
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "삭제권한이 없습니다.");
        }
        this.reviewService.delete(review);
        return String.format("redirect:/product/detail/%s", review.getProduct().getId());
    }
}
