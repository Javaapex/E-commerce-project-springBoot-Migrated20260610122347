package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.CartProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartProductTest {

    @Mock
    private Cart cart;

    @Mock
    private Product product;

    @InjectMocks
    private CartProduct cartProduct;

    @BeforeEach
    void setup() {
        cartProduct = new CartProduct(cart, product);
    }

    @Test
    void testDefaultConstructor() {
        CartProduct defaultCartProduct = new CartProduct();
        assertThat(defaultCartProduct.getCart()).isNull();
        assertThat(defaultCartProduct.getProduct()).isNull();
        assertThat(defaultCartProduct.getId()).isNull();
    }

    @Test
    void testConstructorWithCartAndProduct() {
        CartProduct cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct.getCart()).isSameAs(cart);
        assertThat(cartProduct.getProduct()).isSameAs(product);
        assertThat(cartProduct.getId()).isNotNull();
    }

    @Test
    void testGetCart() {
        CartProduct cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct.getCart()).isSameAs(cart);
    }

    @Test
    void testSetCart() {
        CartProduct cartProduct = new CartProduct(cart, product);
        Cart newCart = new Cart();
        cartProduct.setCart(newCart);
        assertThat(cartProduct.getCart()).isSameAs(newCart);
    }

    @Test
    void testGetProduct() {
        CartProduct cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    void testSetProduct() {
        CartProduct cartProduct = new CartProduct(cart, product);
        Product newProduct = new Product();
        cartProduct.setProduct(newProduct);
        assertThat(cartProduct.getProduct()).isSameAs(newProduct);
    }

    @Test
    void testGetId() {
        CartProduct cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct.getId()).isNotNull();
    }

    @Test
    void testSetId() {
        CartProduct cartProduct = new CartProduct(cart, product);
        CartProductId newId = new CartProductId(cart.getId(), product.getId());
        cartProduct.setId(newId);
        assertThat(cartProduct.getId()).isSameAs(newId);
    }
}