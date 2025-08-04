package com.example.picking.model;

public class Stock {
    public Article article;
    public int quantity;
    public CarrierUnit carrierUnit;
    public Stock(Article article, int quantity, CarrierUnit carrierUnit) {
        this.article = article;
        this.quantity = quantity;
        this.carrierUnit = carrierUnit;
    }
    public Stock(Article article, int quantity) {
		super();
		this.article = article;
		this.quantity = quantity;
	}
	public Stock() {
		// TODO Auto-generated constructor stub
	}
	public Article getArticle() {  
        return article;
    }
    public void setArticle(Article article) {
        this.article = article;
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
