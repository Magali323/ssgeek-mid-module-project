package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.Sale;
import org.junit.Assert;
import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import java.time.LocalDate;
import java.util.List;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class JdbcSaleDaoTest extends BaseDaoTests{

    private static final Sale SALE_1 = new Sale(1,1, LocalDate.parse("2022-01-01"), null);
    private static final Sale SALE_2 = new Sale(2,1, LocalDate.parse("2022-02-01"), LocalDate.parse("2022-02-02"));



    private JdbcSaleDao dao;
    @Before
    public void setup(){
        dao = new JdbcSaleDao(dataSource);
    }

    @Test
    public void getSaleById_with_valid_id_returns_correct_sale(){
        Sale sale = dao.getSaleById(SALE_1.getSaleId());
        Assert.assertNotNull("Can't be null", sale);
        Assert.assertEquals("Sale should match", SALE_1.getSaleId(), sale.getSaleDate());
        assertSalesMatch(SALE_1, sale);




    }
    public void assertSalesMatch(Sale expected, Sale actual){
        Assert.assertEquals(expected.getSaleId(), actual.getSaleId());
        Assert.assertEquals(expected.getCustomerId(), actual.getCustomerId());
        Assert.assertEquals(expected.getSaleDate(), actual.getSaleDate());
        Assert.assertEquals(expected.getShipDate(), actual.getShipDate());
    }




}
