package com.site.portfolio.review;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.site.portfolio.product.Product;
import com.site.portfolio.user.ProductUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService 
{
    private final ReviewRepository reviewRepository;

    public void create(Product product, String content, ProductUser author)
    {
        Review review = new Review();
        review.setContent(content);
        review.setCreateDate(LocalDateTime.now());
        review.setProduct(product);
        review.setAuthor(author);
        this.reviewRepository.save(review);
    }
}
