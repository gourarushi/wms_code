package com.example.picking.model;

import java.util.ArrayList;
import java.util.List;

import javax.naming.NameNotFoundException;

public class Reservation {
	public String id;
    public Article article;
    public int quantity;
    public Stock fromStock;
    private CarrierUnit carrierUnit;  
    
    private static final List<Reservation> allRes = new ArrayList<>();
    public static Reservation getByStock(Stock stockRef) throws NameNotFoundException
    {
        for(final var resByStock : allRes)
        {
            if(resByStock.fromStock.equals( stockRef ))
                return  resByStock;
        }
        throw new NameNotFoundException("Keine Reservierung für Bestand ermittelbar");
    }
    public Reservation()
    {
        allRes.add( this );
    }
    
    public Reservation(Article article, int quantity) {
		super();
		this.article = article;
		this.quantity = quantity;
	}

	public Reservation(Article article, int quantity, CarrierUnit carrierUnit) {
		super();
		this.article = article;
		this.quantity = quantity;
		this.carrierUnit = carrierUnit;
	}
	public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
	public Article getArticle() {
        return article;
    }
    public void setArticle(Article article) {
        this.article = article;
    }
    public Stock getFromStock() {
        return fromStock;
    }   
    public void setFromStock(Stock fromStock) {
        this.fromStock = fromStock;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }  
	public CarrierUnit getCarrierUnit() {
		return carrierUnit;
	}
	public void setCarrierUnit(CarrierUnit carrierUnit) {
		this.carrierUnit = carrierUnit;
	}
    
}
