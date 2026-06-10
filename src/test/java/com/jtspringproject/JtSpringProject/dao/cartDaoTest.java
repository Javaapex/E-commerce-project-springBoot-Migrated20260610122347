package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Cart;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class cartDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartDao cartDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(null);
    }

    @Test
    public void testAddCart() {
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().save(any(Cart.class))).thenReturn(cart);
        Cart addedCart = cartDao.addCart(cart);
        assertEquals(cart, addedCart);
    }

    @Test
    public void testAddCartNull() {
        assertThrows(NullPointerException.class, () -> cartDao.addCart(null));
    }

    @Test
    public void testGetCarts() {
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of(new Cart()));
        List<Cart> carts = cartDao.getCarts();
        assertEquals(1, carts.size());
    }

    @Test
    public void testGetCartsEmpty() {
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of());
        List<Cart> carts = cartDao.getCarts();
        assertEquals(0, carts.size());
    }

    @Test
    public void testUpdateCart() {
        Cart cart = new Cart();
        cartDao.updateCart(cart);
        // No assertion needed as update operation does not return anything
    }

    @Test
    public void testUpdateCartNull() {
        assertThrows(NullPointerException.class, () -> cartDao.updateCart(null));
    }

    @Test
    public void testDeleteCart() {
        Cart cart = new Cart();
        cartDao.deleteCart(cart);
        // No assertion needed as delete operation does not return anything
    }

    @Test
    public void testDeleteCartNull() {
        assertThrows(NullPointerException.class, () -> cartDao.deleteCart(null));
    }
}