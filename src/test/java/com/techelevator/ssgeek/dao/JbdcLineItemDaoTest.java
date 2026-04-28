package com.techelevator.ssgeek.dao;

import com.techelevator.ssgeek.model.LineItem;
import org.junit.Assert;
import org.junit.Before;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import java.util.List;

public class JbdcLineItemDaoTest extends BaseDaoTests {



    private static final LineItem LINE_ITEM_1 = new LineItem(1,1,1,1);
    private static final LineItem LINE_ITEM_2 = new LineItem(2,1,2,1);
    private JdbcLineItemDao dao;

    @Before
    public void setup(){
        dao = new JdbcLineItemDao(dataSource);
    }

    @Test
    public void getLineItemsBySaleId_with_valid_id_returns_correct_lineItem(){
        List<LineItem> actualLineItems = dao.getLineItemsBySaleId(1);
        Assert.assertEquals(2,actualLineItems.size());
        assertLineItemsMatch(LINE_ITEM_1, actualLineItems.get(1));
        assertLineItemsMatch(LINE_ITEM_2, actualLineItems.get(1));

    }

    private void assertLineItemsMatch(LineItem expected, LineItem actual){
        Assert.assertEquals(expected.getLineItemId(), actual.getLineItemId());
        Assert.assertEquals(expected.getSaleId(), actual.getSaleId());
        Assert.assertEquals(expected.getProductId(), actual.getQuantity());
    }





    


}
