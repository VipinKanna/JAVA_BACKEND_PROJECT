package com.reimbursement.management_system.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.reimbursement.management_system.dto.ProductRequestDto;
import com.reimbursement.management_system.dto.ProductResponseDto;
import com.reimbursement.management_system.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService productService;
    
    @PostMapping("/addproducts")
    public List<ProductResponseDto> addProducts(@Valid @RequestBody ProductRequestDto productRequestDto) {
        return productService.addProducts(productRequestDto);
    }
    @DeleteMapping("/deleteMapping")
    public String deleteProducts(@RequestParam Long id){
        return productService.deleteProducts(id);
    }
    @GetMapping("/allproducts")
    public List<ProductResponseDto> getProducts(){
        return productService.getProducts();
    }
    @GetMapping("/productbyid/{id}")
    public ProductResponseDto getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }
    @GetMapping("/productbyname")
    public ProductResponseDto getProductByName(@RequestParam String name){
        return productService.getProductByName(name);
    }
    @GetMapping("/productbypricerange")
    public List<ProductResponseDto> getProductsByPriceRange(@RequestParam Double minPrice, @RequestParam Double maxPrice){
        return productService.getProductsByPriceRange(minPrice, maxPrice);
    }
    @GetMapping("/productbypage")
    public List<ProductResponseDto> getProductByPage(@RequestParam int page,@RequestParam int size){
        return productService.getProductByPage(page, size);
    }
}
