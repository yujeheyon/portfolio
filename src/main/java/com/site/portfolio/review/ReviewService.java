package com.site.portfolio.review;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.site.portfolio.DataNotFoundException;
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

    public Review getReview(Integer id)
    {
        Optional<Review> review = this.reviewRepository.findById(id);
        if(review.isPresent())
        {
            return review.get();
        }else
        {
            throw new DataNotFoundException("review not found");
        }
    }

    public void modify(Review review, String content)
    {
        review.setContent(content);
        review.setModifyDate(LocalDateTime.now());
        this.reviewRepository.save(review);
    }

    public void delete(Review review)
    {
        this.reviewRepository.delete(review);
    }
}
