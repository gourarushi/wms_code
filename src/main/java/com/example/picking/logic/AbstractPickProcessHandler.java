package com.example.picking.logic;

import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

/**
 * Abstract base class for all pick process handlers.
 *
 * Implements the core logic for the Chain of Responsibility pattern,
 * allowing each handler to perform its task and delegate to the next.
 */
public abstract class AbstractPickProcessHandler implements PickProcessHandler {
    protected PickProcessHandler next;

    public void setNext(PickProcessHandler next) {
        this.next = next;
    }

    /**
     * Entry point for handling the pick process.
     * Executes the current step and passes control to the next handler, if any.
     *
     * @param reservation 
     * 		  The reservation being processed.
     * @param stock       
     * 		  The current stock related to the reservation.
     */
    public void handle(Reservation reservation, Stock stock) {
        process(reservation, stock);
        if (next != null) {
            next.handle(reservation, stock);
        }
    }

    /**
     * Abstract method that must be implemented by concrete handlers.
     * Contains the logic specific to each step in the picking process.
     *
     * @param reservation 
     * 		  The reservation being processed.
     * @param stock       
     * 		  The current stock related to the reservation.
     */
    protected abstract void process(Reservation reservation, Stock stock);
}