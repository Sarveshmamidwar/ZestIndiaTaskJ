package com.ZestIndiaTask.Controller;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ZestIndiaTask.Entity.Item;
import com.ZestIndiaTask.Entity.Product;
import com.ZestIndiaTask.Repository.ProductRepository;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	@Autowired
	private ProductRepository productRepository;

    @PostMapping
    public Product create(@RequestBody Product product) {

        product.setCreatedBy("ADMIN");
        product.setCreatedOn(LocalDateTime.now());

        return productRepository.save(product);
    }

    @GetMapping
    public Page<Product> getAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product req) {

        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));

        p.setProductName(req.getProductName());
        p.setModifiedBy("ADMIN");
        p.setModifiedOn(LocalDateTime.now());

        return productRepository.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }

    // Assignment Requirement
    @GetMapping("/{id}/items")
    public List<Item> getItems(@PathVariable Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));

        return product.getItems();
    }
}
