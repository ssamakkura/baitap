package com.example.baitap.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.baitap.Model.Categories;
import com.example.baitap.Model.Product;
import com.example.baitap.Service.CategoryService;
import com.example.baitap.Service.ProductService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@Autowired
	private CategoryService categoryService;

	@GetMapping()
	public String Index(Model model) {
		model.addAttribute("listproduct", productService.getAll());
		return "product/product";
	}

	@GetMapping("/create")
	public String Create(Model model) {
		model.addAttribute("product", new Product());
		model.addAttribute("categories", categoryService.getAll());
		return "product/create";
	}

	@PostMapping("/create")
	public String Create(@Valid Product newProduct, BindingResult result,
			@RequestParam("category.id") int categoryId,
			@RequestParam("imageProduct") MultipartFile imageProduct, Model model) {

		if (result.hasErrors()) {
			model.addAttribute("product", newProduct);
			model.addAttribute("categories", categoryService.getAll());
			return "product/create";
		}

		productService.updateImage(newProduct, imageProduct);
		Categories selectedCategory = categoryService.get(categoryId);
		newProduct.setCategory(selectedCategory);
		productService.add(newProduct);
		return "redirect:/products";
	}

	@GetMapping("/edit/{id}")
	public String Edit(@PathVariable int id, Model model) {
		Product find = productService.get(id);
		if (find == null)
			return "error/404";

		model.addAttribute("product", find);
		model.addAttribute("categories", categoryService.getAll());
		return "product/edit";
	}

	@PostMapping("/edit")
	public String Edit(@Valid Product editProduct, BindingResult result,
			@RequestParam("imageProduct") MultipartFile imageProduct, Model model) {

		if (result.hasErrors()) {
			model.addAttribute("product", editProduct);
			model.addAttribute("categories", categoryService.getAll());
			return "product/edit";
		}

		if (imageProduct != null && !imageProduct.isEmpty()) {
			productService.updateImage(editProduct, imageProduct);
		}
		productService.update(editProduct);
		return "redirect:/products";
	}

}
