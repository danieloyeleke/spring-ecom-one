package com.example.spring_ecom_one.controller;

import com.example.spring_ecom_one.model.Product;
import com.example.spring_ecom_one.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller
@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String index(){
        return "index";
    }
    @GetMapping("/sent")
    public String pFrom(){
        return "Home";
    }

    @GetMapping("/login")
    public String showLogin() {
        return "login"; // resolves to /WEB-INF/jsp/login.jsp
    }

    @PostMapping("/welcome")
    public String welcome(@RequestParam String username, Model model) {
        model.addAttribute("username", username);
        return "welcome"; // resolves to /WEB-INF/jsp/welcome.jsp
    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return service.getProductById(id);
    }
}
