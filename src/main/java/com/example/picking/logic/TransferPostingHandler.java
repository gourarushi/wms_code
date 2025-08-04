package com.example.picking.logic;

import com.example.picking.model.Article;
import com.example.picking.model.CarrierUnit;
import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * TransferPostingHandler handles the process of transferring stock quantities 
 * from a source stock to a target carrier unit as specified by a reservation.
 * 
 */
public class TransferPostingHandler extends AbstractPickProcessHandler {
	/**
     * Processes the transfer of stock based on the given reservation and source stock.
     *
     * @param reservation 
     * 		  The reservation detailing the quantity to transfer and target carrier
     * @param sourceStock 
     * 		  The source stock from which quantity will be deducted
     */
    @Override
    protected void process(Reservation reservation, Stock sourceStock) {
    	int reservedQty = reservation.getQuantity();

    	// 1. Deduct the reserved quantity from the source stock
        // Check if the source stock has enough quantity to fulfill the reservation
        if (sourceStock.getQuantity() < reservedQty) {
            throw new IllegalStateException("Transfer failed: not enough quantity in source stock.");
        }

        sourceStock.setQuantity(sourceStock.getQuantity() - reservedQty);
        System.out.println("TransferPosting: Deducted " + reservedQty + " from source.");

        // 2. Post (add) to target CarrierUnit
        CarrierUnit targetCarrier = reservation.getCarrierUnit();
        Article article = reservation.getArticle();

        // Check if the target carrier already contains stock of this article
        Stock targetStock = targetCarrier.getStockByArticle(article);
        if (targetStock != null) {
            // If yes, increase the quantity of the existing stock by the reserved amount
            targetStock.setQuantity(targetStock.getQuantity() + reservedQty);
        } else {
        	// Otherwise, create a new stock entry with the reserved quantity
            targetStock = new Stock(article, reservedQty);
            targetCarrier.addStock(targetStock);
        }

        System.out.println("TransferPosting: Added " + reservedQty + " to target carrier.");
    
    }
}