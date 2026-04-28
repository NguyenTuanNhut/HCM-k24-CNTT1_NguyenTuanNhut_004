package com.re.nanglucss08.controller;

import com.re.nanglucss08.model.Product;
import com.re.nanglucss08.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService service = new ProductService();

    @GetMapping
    public String list(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "sort", required = false) String sort,
            @RequestParam(name = "dir", defaultValue = "asc") String dir,
            Model model
    ) {
        List<Product> list = service.search(keyword);
        list = service.sort(list, sort, dir);

        int size = 5;
        int totalPage = (int) Math.ceil((double) list.size() / size);

        List<Product> pageList = service.paginate(list, page, size);

        model.addAttribute("products", pageList);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("keyword", keyword);

        return "product-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("product") Product product,
                      BindingResult result) {
        if (result.hasErrors()) {
            return "product-form";
        }
        service.save(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", service.findById(id));
        return "product-form";
    }

    @PostMapping("/edit")
    public String edit(@Valid @ModelAttribute("product") Product product,
                       BindingResult result) {
        if (result.hasErrors()) {
            return "product-form";
        }
        service.update(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/products";
    }
}
