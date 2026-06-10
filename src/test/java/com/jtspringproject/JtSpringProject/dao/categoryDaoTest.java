package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class categoryDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @InjectMocks
    private categoryDao categoryDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    public void testAddCategory() {
        // Arrange
        String name = "Test Category";
        when(session.save(any(Category.class))).thenReturn(new Category());

        // Act
        Category category = categoryDao.addCategory(name);

        // Assert
        assertThat(category.getName()).isEqualTo(name);
        verify(session, times(1)).save(any(Category.class));
    }

    @Test
    public void testAddCategoryNullName() {
        // Act and Assert
        assertThatThrownBy(() -> categoryDao.addCategory(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetCategories() {
        // Arrange
        Category category1 = new Category();
        category1.setName("Category 1");
        Category category2 = new Category();
        category2.setName("Category 2");
        when(session.createQuery("from CATEGORY", Category.class).list()).thenReturn(List.of(category1, category2));

        // Act
        List<Category> categories = categoryDao.getCategories();

        // Assert
        assertThat(categories).hasSize(2);
        assertThat(categories.get(0).getName()).isEqualTo("Category 1");
        assertThat(categories.get(1).getName()).isEqualTo("Category 2");
    }

    @Test
    public void testDeleteCategory() {
        // Arrange
        int id = 1;
        Category category = new Category();
        category.setId(id);
        when(session.get(Category.class, id)).thenReturn(category);

        // Act
        boolean result = categoryDao.deleteCategory(id);

        // Assert
        assertThat(result).isTrue();
        verify(session, times(1)).delete(category);
    }

    @Test
    public void testDeleteCategoryNotFound() {
        // Arrange
        int id = 1;
        when(session.get(Category.class, id)).thenReturn(null);

        // Act and Assert
        assertThat(categoryDao.deleteCategory(id)).isFalse();
    }

    @Test
    public void testUpdateCategory() {
        // Arrange
        int id = 1;
        String name = "Updated Category";
        Category category = new Category();
        category.setId(id);
        when(session.get(Category.class, id)).thenReturn(category);

        // Act
        Category updatedCategory = categoryDao.updateCategory(id, name);

        // Assert
        assertThat(updatedCategory.getName()).isEqualTo(name);
        verify(session, times(1)).update(category);
    }

    @Test
    public void testUpdateCategoryNotFound() {
        // Arrange
        int id = 1;
        String name = "Updated Category";
        when(session.get(Category.class, id)).thenReturn(null);

        // Act and Assert
        assertThat(categoryDao.updateCategory(id, name)).isNull();
    }

    @Test
    public void testGetCategory() {
        // Arrange
        int id = 1;
        Category category = new Category();
        category.setId(id);
        when(session.get(Category.class, id)).thenReturn(category);

        // Act
        Category retrievedCategory = categoryDao.getCategory(id);

        // Assert
        assertThat(retrievedCategory).isEqualTo(category);
    }

    @Test
    public void testGetCategoryNotFound() {
        // Arrange
        int id = 1;
        when(session.get(Category.class, id)).thenReturn(null);

        // Act and Assert
        assertThat(categoryDao.getCategory(id)).isNull();
    }
}