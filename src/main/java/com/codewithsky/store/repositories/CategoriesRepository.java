package com.codewithsky.store.repositories;

import com.codewithsky.store.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoriesRepository extends CrudRepository<Category, Integer> {
}
