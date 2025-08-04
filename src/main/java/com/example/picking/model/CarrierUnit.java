package com.example.picking.model;

import java.util.ArrayList;
import java.util.List;

import com.example.picking.config.CarrierType;

public class CarrierUnit {
    public String id;
    public CarrierType type;
    public String location;
    public List<Stock> contents = new ArrayList<>();
    
    
	public CarrierUnit() {
		super();
	}
	public CarrierUnit(CarrierType type) {
		this.type = type;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public CarrierType getType() {
		return type;
	}
	public void setType(CarrierType type) {
		this.type = type;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public List<Stock> getContents() {
		return contents;
	}
	public void setContents(List<Stock> contents) {
		this.contents = contents;
	}
	 public void addStock(Stock stock) {
	        contents.add(stock);
	    }
	public Stock getStockByArticle(Article article) {
		for (Stock stock : contents) {
            if (stock.getArticle().getId().equals(article.getId())) {
                return stock;
            }
        }
        return null;
	}
}
