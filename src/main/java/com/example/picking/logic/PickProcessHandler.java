package com.example.picking.logic;

import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * Interface representing a handler in the picking process chain.
 * This interface is a key part of the Chain of Responsibility pattern.
 */
public interface PickProcessHandler {
	/**
     * Sets the next handler in the chain.
     * This method allows chaining multiple handlers dynamically at runtime.
     *
     * @param next 
     * 		  The next handler to execute after this one.
     */
    void setNext(PickProcessHandler next);
    /**
     * Implementations must perform their logic and pass control to the next handler, if defined.
     *
     * @param reservation 
     * 		  The reservation to be processed.
     * @param stock       
     * 		  The current stock from which the reservation is fulfilled.
     */
    void handle(Reservation reservation, Stock stock);
}
