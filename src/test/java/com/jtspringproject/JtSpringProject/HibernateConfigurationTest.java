package com.jtspringproject.JtSpringProject;

.jtspringproject.JtSpringProject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class HibernateConfigurationTest {

    @Mock
    private Properties hibernateProperties;

    @Mock
    private DriverManagerDataSource dataSource;

    @InjectMocks
    private HibernateConfiguration hibernateConfiguration;

    @BeforeEach
    public void setup() {
        when(hibernateProperties.put("hibernate.dialect", any(String.class))).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.show_sql", any(String.class))).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.hbm2ddl.auto", any(String.class))).thenReturn(hibernateProperties);
        when(hibernateConfiguration.DRIVER).thenReturn("driver");
        when(hibernateConfiguration.URL).thenReturn("url");
        when(hibernateConfiguration.USERNAME).thenReturn("username");
        when(hibernateConfiguration.PASSWORD).thenReturn("password");
        when(hibernateConfiguration.DIALECT).thenReturn("dialect");
        when(hibernateConfiguration.SHOW_SQL).thenReturn("show_sql");
        when(hibernateConfiguration.HBM2DDL_AUTO).thenReturn("hbm2ddl_auto");
        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn("packages_to_scan");
    }

    @Test
    public void testDataSource() {
        DataSource dataSource = hibernateConfiguration.dataSource();
        assertThat(dataSource).isNotNull();
        assertThat(dataSource.getDriverClassName()).isEqualTo("driver");
        assertThat(dataSource.getUrl()).isEqualTo("url");
        assertThat(dataSource.getUsername()).isEqualTo("username");
        assertThat(dataSource.getPassword()).isEqualTo("password");
    }

    @Test
    public void testSessionFactory() {
        LocalSessionFactoryBean sessionFactory = hibernateConfiguration.sessionFactory();
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.getDataSource()).isSameAs(dataSource);
        assertThat(sessionFactory.getPackagesToScan()).isEqualTo("packages_to_scan");
        Properties hibernateProperties = sessionFactory.getHibernateProperties();
        assertThat(hibernateProperties).isNotNull();
        assertThat(hibernateProperties.getProperty("hibernate.dialect")).isEqualTo("dialect");
        assertThat(hibernateProperties.getProperty("hibernate.show_sql")).isEqualTo("show_sql");
        assertThat(hibernateProperties.getProperty("hibernate.hbm2ddl.auto")).isEqualTo("hbm2ddl_auto");
    }

    @Test
    public void testTransactionManager() {
        HibernateTransactionManager transactionManager = hibernateConfiguration.transactionManager();
        assertThat(transactionManager).isNotNull();
        assertThat(transactionManager.getSessionFactory()).isSameAs(hibernateConfiguration.sessionFactory().getObject());
    }

    @Test
    public void testDataSourceNullDriver() {
        when(hibernateConfiguration.DRIVER).thenReturn(null);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.dataSource());
    }

    @Test
    public void testSessionFactoryNullPackagesToScan() {
        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn(null);
        assertThrows(NullPointerException.class, () -> hibernateConfiguration.sessionFactory());
    }
}