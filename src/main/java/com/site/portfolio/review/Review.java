package com.site.portfolio.review;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.site.portfolio.product.Product;
import com.site.portfolio.user.ProductUser;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Review 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200, nullable = false)
    private String content;

    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    @ManyToOne
    private Product product;

    @ManyToOne
    private ProductUser author;

    public String getformattedCreateDate()
    {
        return this.createDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public String getformattedModifyDate()
    {
        return this.modifyDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
