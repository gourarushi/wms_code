package com.example.picking.logic;

import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * Handler for verifying that the article in the reservation
 * matches the article in the stock.
 *
 * This is the first check in the picking process to ensure
 * that the correct item is being picked from stock.
 */
public class ItemCheckHandler extends AbstractPickProcessHandler {
	/**
     * Compares the article ID in the reservation against the article ID in the stock.
     * Throws an exception if they do not match.
     *
     * @param reservation 
     * 		  The reservation to be processed.
     * @param stock       
     *        The stock from which the article is picked.
     */
    @Override
    protected void process(Reservation reservation, Stock stock) {
        if (!reservation.getArticle().getId().equals(stock.getArticle().getId())) {
            throw new IllegalArgumentException("Item check failed: Article mismatch");
        }
        // If IDs match, the check is passed
        System.out.println("ItemCheck passed.");
    }
}