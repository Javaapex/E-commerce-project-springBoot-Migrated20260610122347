package com.jtspringproject.JtSpringProject.controller;

.jtspringproject.JtSpringProject.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminControllerTest {

    @Mock
    private userService userService;

    @Mock
    private categoryService categoryService;

    @Mock
    private productService productService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    public void setup() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("username", "password"));
    }

    @Test
    public void testIndex() {
        Model model = new Model();
        String result = adminController.index(model);
        assertEquals("index", result);
    }

    @Test
    public void testAdminLogin() {
        ModelAndView modelAndView = adminController.adminLogin(null);
        assertEquals("adminlogin", modelAndView.getViewName());
    }

    @Test
    public void testAdminLoginWithError() {
        ModelAndView modelAndView = adminController.adminLogin("true");
        assertEquals("adminlogin", modelAndView.getViewName());
        assertEquals("Invalid username or password. Please try again.", modelAndView.getModel().get("msg"));
    }

    @Test
    public void testAdminHome() {
        ModelAndView modelAndView = adminController.adminHome();
        assertEquals("adminHome", modelAndView.getViewName());
    }

    @Test
    public void testGetCategories() {
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        ModelAndView modelAndView = adminController.getCategories();
        assertEquals(VIEW_CATEGORIES, modelAndView.getViewName());
        assertEquals(1, modelAndView.getModel().get(VIEW_CATEGORIES).size());
    }

    @Test
    public void testAddCategory() {
        when(categoryService.addCategory(any())).thenReturn(true);
        String result = adminController.addCategory("categoryname");
        assertEquals("redirect:categories", result);
    }

    @Test
    public void testDeleteCategory() {
        when(categoryService.deleteCategory(any())).thenReturn(true);
        String result = adminController.deleteCategory(1);
        assertEquals(REDIRECT_ADMIN_CATEGORIES, result);
    }

    @Test
    public void testUpdateCategory() {
        when(categoryService.updateCategory(any(), any())).thenReturn(true);
        String result = adminController.updateCategory(1, "categoryname");
        assertEquals(REDIRECT_ADMIN_CATEGORIES, result);
    }

    @Test
    public void testGetProducts() {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        ModelAndView modelAndView = adminController.getProducts();
        assertEquals("products", modelAndView.getViewName());
        assertEquals(1, modelAndView.getModel().get("products").size());
    }

    @Test
    public void testGetProductsEmpty() {
        when(productService.getProducts()).thenReturn(List.of());
        ModelAndView modelAndView = adminController.getProducts();
        assertEquals("products", modelAndView.getViewName());
        assertEquals("No products are available", modelAndView.getModel().get("msg"));
    }

    @Test
    public void testAddProduct() {
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        ModelAndView modelAndView = adminController.addProduct();
        assertEquals("productsAdd", modelAndView.getViewName());
    }

    @Test
    public void testAddProductPost() {
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        when(productService.addProduct(any())).thenReturn(true);
        String result = adminController.addProduct("name", 1, 10, 10, 10, "description", "image");
        assertEquals(REDIRECT_ADMIN_PRODUCTS, result);
    }

    @Test
    public void testGetUpdateProductPage() {
        when(productService.getProduct(any())).thenReturn(new Product());
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        ModelAndView modelAndView = adminController.getUpdateProductPage(1);
        assertEquals("productsUpdate", modelAndView.getViewName());
    }

    @Test
    public void testUpdateProduct() {
        when(productService.updateProduct(any(), any())).thenReturn(true);
        when(categoryService.getCategories()).thenReturn(List.of(new Category()));
        String result = adminController.updateProduct(1, "name", 1, 10, 10, 10, "description", "image");
        assertEquals(REDIRECT_ADMIN_PRODUCTS, result);
    }

    @Test
    public void testRemoveProduct() {
        when(productService.deleteProduct(any())).thenReturn(true);
        String result = adminController.removeProduct(1);
        assertEquals(REDIRECT_ADMIN_PRODUCTS, result);
    }

    @Test
    public void testRedirectProductsPost() {
        String result = adminController.redirectProductsPost();
        assertEquals(REDIRECT_ADMIN_CATEGORIES, result);
    }

    @Test
    public void testGetCustomerDetail() {
        when(userService.getUsers()).thenReturn(List.of(new User()));
        ModelAndView modelAndView = adminController.getCustomerDetail();
        assertEquals("displayCustomers", modelAndView.getViewName());
    }

    @Test
    public void testProfileDisplay() {
        when(userService.getUserByUsername(any())).thenReturn(new User());
        String result = adminController.profileDisplay(new Model());
        assertEquals("updateProfile", result);
    }

    @Test
    public void testUpdateUserProfile() {
        when(userService.updateUserProfile(any(), any(), any(), any(), any())).thenReturn(new User());
        String result = adminController.updateUserProfile(1, "username", "email", "password", "address");
        assertEquals("redirect:index", result);
    }

    @Test
    public void testRefreshAuthenticatedPrincipal() {
        adminController.refreshAuthenticatedPrincipal("username");
        verify(SecurityContextHolder.getContext()).setAuthentication(any());
    }
}