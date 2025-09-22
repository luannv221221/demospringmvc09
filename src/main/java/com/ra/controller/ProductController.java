package com.ra.controller;

import com.ra.model.dao.ProductDAO;
import com.ra.model.entity.Product;
import com.ra.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @GetMapping("")
    public String index(Model model,
                        @RequestParam(name = "page",defaultValue = "1") int currentPage,
                        @RequestParam(name = "size",defaultValue = "5") int size,
                        @RequestParam(name = "keyword",defaultValue = "",required = false) String keyword
    ) {

//        List<Product> products = productService.findAll();
        // phan trang
        List<Product> products = productService.getProductWithPagination(currentPage, size,keyword);
        model.addAttribute("products",products);
        // can biet tong so san pham
        int totalProduct = productService.findAll().size();
        int totalPage = (int) Math.ceil(totalProduct / (double) size);
        // ve nha doi cai totalPage thi goi cai count
        // biet trang hien tai
        model.addAttribute("totalPage",totalPage);
        model.addAttribute("currentPage",currentPage);
        return "product";
    }
}
