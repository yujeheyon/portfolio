package com.site.portfolio.review;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewForm 
{
    @NotEmpty(message = "리뷰를 입력해주세요.")
    private String content;
}
