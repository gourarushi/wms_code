package com.example.picking.executor;

import java.util.List;

import com.example.picking.logic.PickProcessHandler;
import com.example.picking.model.Reservation;
import com.example.picking.model.Stock;

import java.util.ArrayList;

public class PickProcessChain {
    private final List<PickProcessHandler> handlers;

    public PickProcessChain(List<PickProcessHandler> handlers) {
        this.handlers = handlers;
    }

    public PickProcessChain() {
		this.handlers = new ArrayList<>();
	}

    /**
     * Adds a handler to the end of the chain.
     * Automatically links the previous handler to the new one by setting its "next" handler.
     * 
     * @param handler 
     * 		  The handler to add.
     */
	public void addHandler(PickProcessHandler handler) {
		if (!handlers.isEmpty()) {
            // Set the 'next' reference of the last handler to the new one
            handlers.get(handlers.size() - 1).setNext(handler);
        }
        handlers.add(handler);
    }

	/**
     * Executes the chain of handlers for a given reservation and stock.
     * 
     * @param reservation 
     * 		  The reservation to be processed.
     * @param stock 
     * 		  The current stock related to the reservation.
     */
    public void execute(Reservation reservation, Stock stock) {
    	if (!handlers.isEmpty()) {
            // Start the chain by calling the first handler
        for (PickProcessHandler handler : handlers) {
            handler.handle(reservation, stock);
        }
      }
   }
}
