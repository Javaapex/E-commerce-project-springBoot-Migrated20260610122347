package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@ExtendWith(MockitoExtension.class)
public class CategoryTest {

    @Mock
    private Category category;

    @InjectMocks
    private Category categoryInstance;

    @BeforeEach
    void setup() {
        categoryInstance = new Category();
    }

    @Test
    void testGetId() {
        // Test normal case
        categoryInstance.setId(1);
        assertEquals(1, categoryInstance.getId());

        // Test null case
        categoryInstance.setId(null);
        assertThrows(NullPointerException.class, () -> categoryInstance.getId());
    }

    @Test
    void testSetId() {
        // Test normal case
        categoryInstance.setId(1);
        assertEquals(1, categoryInstance.getId());

        // Test null case
        categoryInstance.setId(null);
        assertEquals(null, categoryInstance.getId());
    }

    @Test
    void testGetName() {
        // Test normal case
        categoryInstance.setName("Test");
        assertEquals("Test", categoryInstance.getName());

        // Test null case
        categoryInstance.setName(null);
        assertEquals(null, categoryInstance.getName());
    }

    @Test
    void testSetName() {
        // Test normal case
        categoryInstance.setName("Test");
        assertEquals("Test", categoryInstance.getName());

        // Test null case
        categoryInstance.setName(null);
        assertEquals(null, categoryInstance.getName());
    }
}