package kh.edu.istad.restapi.repository;


import kh.edu.istad.stockMS.model.Category;
import kh.edu.istad.stockMS.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon() {
        Integer id = 1;
        String icon = "electronic.png";
        categoryRepository.updateCategoryIcon(id, icon);
    }

    @Test
   void testFilterCategories() {
       String name ="bobi";
        Sort sort = Sort.by(Sort.Direction.DESC, "id","name");
        List<Category> categories = categoryRepository.filterCategories(name,sort);
        categories.forEach(category -> {
            IO.println("Category found: "
                        + category.getId()+ " - " + category.getName());
                });
    }
}
