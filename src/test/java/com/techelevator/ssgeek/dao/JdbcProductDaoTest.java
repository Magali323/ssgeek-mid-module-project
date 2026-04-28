package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Product;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

import java.math.BigDecimal;

public class JdbcProductDaoTest extends BaseDaoTests {

    private static final Product PRODUCT_1 = new Product(1,"Product 1", "Description 1", 9.99,"product-1.png");
    private static final Product PRODUCT_2 = new Product(2, "Product 2", "Description 2", 19.00, "product-2.png");
    private JdbcProductDao dao;
    @Before
    public void setup(){
        dao = new JdbcProductDao(dataSource);
    }
    @Test
    public void getProductById_with_valid_id_returns_correct_product(){
        Product product = new Product();
        Assert.assertNotNull("Can't be null", product);
        Assert.assertEquals("Customer should match", PRODUCT_1.getProductId(), product.getProductId());
        assertProductsMatch(PRODUCT_1, product);

    }

    private void assertProductsMatch(Product expected, Product actual){
        Assert.assertEquals(expected.getProductId(), actual.getProductId());
        Assert.assertEquals(expected.getName(), actual.getName());
        Assert.assertEquals(expected.getDescription(), actual.getDescription());
        Assert.assertEquals(expected.getPrice(), actual.getPrice());
        Assert.assertEquals(expected.getImageName(), actual.getImageName());
    }







}
