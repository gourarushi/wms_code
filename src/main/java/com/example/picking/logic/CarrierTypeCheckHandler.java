package com.example.picking.logic;

import com.example.picking.config.CarrierType;
import com.example.picking.model.CarrierUnit;
import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * Handler for validating carrier type compatibility based on article ID prefix.
 *
 * Rule:
 * - Articles starting with "P-" must go to a PALLET.
 * - Articles starting with "S-" must go to either a SMALL_BIN or a TROLLEY.
 */
public class CarrierTypeCheckHandler extends AbstractPickProcessHandler {
	/**
     * Validates the compatibility between the article type (based on ID prefix)
     * and the carrier type of the source stock.
     *
     * @param reservation 
     * 		  The reservation to be processed.
     * @param stock       
     * 		  The current stock (may not be used in this step).
     */
    @Override
    protected void process(Reservation reservation, Stock stock) {
    	String reservationId = reservation.getArticle().getId();
        CarrierUnit carrier = reservation.getFromStock().getCarrierUnit(); // Assume this is assigned before picking
        CarrierType type = carrier.getType();

        // Rule: Items starting with "P-" must go to PALLET
        if (reservationId.startsWith("P-") && type != CarrierType.PALLET) {
        	System.out.println("CarrierTypeCheck failed.");
            throw new IllegalArgumentException("Carrier type check failed: P- items must go to PALLET");
        }
        
        // Rule: Items starting with "S-" must go to SMALL_BIN or TROLLEY
        if (reservationId.startsWith("S-") && !(type == CarrierType.SMALL_BIN || type == CarrierType.TROLLEY)) {
        	System.out.println("CarrierTypeCheck failed.");
            throw new IllegalArgumentException("Carrier type check failed: S- items must go to SMALL_BIN or TROLLEY");
        }

     // All checks passed
        System.out.println("CarrierTypeCheck passed.");
    }
}