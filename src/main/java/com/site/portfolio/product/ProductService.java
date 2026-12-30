package com.site.portfolio.product;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.site.portfolio.DataNotFoundException;
import com.site.portfolio.user.ProductUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService 
{
    private final ProductRepository productRepository;

    public Page<Product> getList(int page)
    {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "id"));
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

    public void create(String name, Integer price, String description, ProductUser user)
    {
        Product productValue = new Product();
        productValue.setName(name);
        productValue.setPrice(price);
        productValue.setDescription(description);
        productValue.setAuthor(user);
        this.productRepository.save(productValue);
    }

    public void modify(Product product, String name, Integer price, String description)
    {
        product.setName(name);
        product.setPrice(price);
        product.setDescription(description);
        this.productRepository.save(product);
    }

    public void delete(Product product)
    {
        this.productRepository.delete(product);
    }
}
