package com.example.picking;

import org.junit.jupiter.api.Test;

import com.example.picking.config.CarrierType;
import com.example.picking.executor.PickProcessChain;
import com.example.picking.logic.CarrierTypeCheckHandler;
import com.example.picking.logic.ItemCheckHandler;
import com.example.picking.logic.QuantityCheckHandler;
import com.example.picking.logic.TransferPostingHandler;
import com.example.picking.model.Article;
import com.example.picking.model.CarrierUnit;
import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PickProcessChainTest {
    static Article article1 = new Article(), article2 = new Article();
    static CarrierUnit sourceUnit = new CarrierUnit(), targetUnit = new CarrierUnit();
    static Stock stock = new Stock();
    static Reservation reservation = new Reservation();

    static {
        article1.id = "P-100";
        article1.name = "Palettenware 100";

        article2.id = "S-200";
        article2.name = "Kleinartikel 200";

        sourceUnit.id = "SRC-001";
        sourceUnit.type = CarrierType.PALLET;
        sourceUnit.location = "REGAL-01";

        targetUnit.id = "TGT-001";
        targetUnit.type = CarrierType.PALLET;
        targetUnit.location = "PACKTISCH-02";

        stock.article = article1;
        stock.quantity = 10;
        stock.carrierUnit = sourceUnit;
        sourceUnit.contents.add(stock);

        reservation.id = "RES-001";
        reservation.article = article1;
        reservation.quantity = 5;
        reservation.fromStock = stock;
    }

    @Test
    void testItemCheckHandler_success() {
        PickProcessChain chain = new PickProcessChain();
        chain.addHandler(new ItemCheckHandler());

        assertDoesNotThrow(() -> chain.execute(reservation, stock));
    }

    @Test
    void testQuantityCheckHandler_success() {
    PickProcessChain chain = new PickProcessChain();
    chain.addHandler(new ItemCheckHandler());
    chain.addHandler(new QuantityCheckHandler());

    assertDoesNotThrow(() -> chain.execute(reservation, stock));
    }

    @Test
    void testQuantityCheckHandler_failure() {
    Reservation reservation = new Reservation(article1, 15); // Too much
    PickProcessChain chain = new PickProcessChain();
    chain.addHandler(new ItemCheckHandler());
    chain.addHandler(new QuantityCheckHandler());

    Exception exception = assertThrows(IllegalArgumentException.class, () -> chain.execute(reservation, stock));
    assertEquals("Quantity check failed: reserved quantity exceeds available stock.", exception.getMessage());
    }
    
    @Test
    public void testCarrierTypeCheckHandler_success() {
        PickProcessChain chain = new PickProcessChain();
        chain.addHandler(new ItemCheckHandler());
        chain.addHandler(new QuantityCheckHandler());
        chain.addHandler(new CarrierTypeCheckHandler());

        assertDoesNotThrow(() -> chain.execute(reservation, stock));
    }

    @Test
    public void testCarrierTypeCheckHandler_failure_wrongCarrier() {
        CarrierUnit trolley = new CarrierUnit(CarrierType.TROLLEY);
        Stock stock = new Stock(article1, 10, trolley);
        
        Reservation reservation = new Reservation(article1, 5, trolley);
        reservation.setFromStock(stock);

        PickProcessChain chain = new PickProcessChain();
        chain.addHandler(new ItemCheckHandler());
        chain.addHandler(new QuantityCheckHandler());
        chain.addHandler(new CarrierTypeCheckHandler());

        Exception ex = assertThrows(IllegalArgumentException.class, () -> chain.execute(reservation, stock));
        assertEquals("Carrier type check failed: P- items must go to PALLET", ex.getMessage());
    }

    @Test
    public void testTransferPostingHandler_success() {
    	CarrierUnit trolley = new CarrierUnit(CarrierType.PALLET);
        Stock stock = new Stock(article1, 30, trolley);

        Reservation reservation = new Reservation(article1, 5, targetUnit);
        reservation.setFromStock(stock);

        PickProcessChain chain = new PickProcessChain();
        chain.addHandler(new ItemCheckHandler());
        chain.addHandler(new QuantityCheckHandler());
        chain.addHandler(new CarrierTypeCheckHandler());
        chain.addHandler(new TransferPostingHandler());

        chain.execute(reservation, stock);

        assertEquals(10, stock.getQuantity());
        assertEquals(1, targetUnit.getContents().size());
        assertEquals(20, targetUnit.getContents().get(0).getQuantity());
    }
}
