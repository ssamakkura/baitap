package com.example.baitap.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.baitap.Model.Categories;

@Service
public class CategoryService {

	private final List<Categories> listCategory = new ArrayList<>();

	public CategoryService() {
		// sample categories
		listCategory.add(new Categories(1, "Electronics"));
		listCategory.add(new Categories(2, "Books"));
		listCategory.add(new Categories(3, "Clothing"));
	}

	public List<Categories> getAll() {
		return listCategory;
	}

	public Categories get(int id) {
		return listCategory.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
	}

}
