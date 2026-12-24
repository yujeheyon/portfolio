package com.site.portfolio.product;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.site.portfolio.DataNotFoundException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService 
{
    private final ProductRepository productRepository;

    public Page<Product> getList(int page)
    {
        Pageable pageable = PageRequest.of(page, 10);
        return this.productRepository.findAll(pageable);
    }

    public Product getProduct(Integer id)
    {
        Optional<Product> product = this.productRepository.findById(id);
        if(product.isPresent())
        {
            return product.get();
        }else
        {
            throw new DataNotFoundException("product not found");
        }
    }

    public void create(String name, Integer price, String description)
    {
        Product productValue = new Product();
        productValue.setName(name);
        productValue.setPrice(price);
        productValue.setDescription(description);
        this.productRepository.save(productValue);
    }
}
