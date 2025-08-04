package com.example.picking.logic;

import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * Handler responsible for checking that the reserved quantity
 * does not exceed the available stock quantity.
 *
 * This step ensures that overbooking does not occur during the picking process.
 */
public class QuantityCheckHandler extends AbstractPickProcessHandler {
	/**
     * Compares the reservation quantity with the current stock quantity.
     * Throws an exception if the reserved quantity is greater than what’s available.
     *
     * @param reservation 
     * 		  The reservation containing the quantity to be picked.
     * @param stock       
     * 		  The stock from which the item is to be picked.
     */
    @Override
    protected void process(Reservation reservation, Stock stock) {
    	int reservedQty = reservation.getQuantity();
    	int stockQty = stock.getQuantity();
        if (reservedQty > stockQty) {
        	System.out.println("QuantityCheck failed.");
            throw new IllegalArgumentException("Quantity check failed: reserved quantity exceeds available stock.");
        }
        // Passed the quantity validation
        System.out.println("QuantityCheck passed.");
    }
}