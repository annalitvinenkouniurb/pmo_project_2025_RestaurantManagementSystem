/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniurb.RestaurantMS.stockorder;

import it.uniurb.RestaurantMS.ingredient.Ingredient;
import java.util.HashMap;


/**
 *
 * @author lucapaolillo
 */
public class StockOrder {
    private final int stockOrderID;
    private String stockOrderName;
    private final HashMap<Ingredient, Double> orderList;
    
    /**
     * Constructor.
     * @param id Stock order ID.
     * @param name Stock order name.
     */
    public StockOrder(int id, String name){
        this.stockOrderID = id;
        this.stockOrderName = name;
        this.orderList = new HashMap<>();
    }
    
    /**
     * Method to add ingredient to the stock order.
     * @param ingr Ingredient to add.
     * @param quantity Quantity to add.
     */
    
    /**
     * Method to get the stock order ID.
     * @return Return stock order ID.
     */
    public int getStockOrderID(){
        return this.stockOrderID;
    }
    
    /**
     * Method to get stock order name.
     * @return Return stock order name.
     */
    public String getStockOrderName(){
        return this.stockOrderName;
    }
    
    /**
     * Method used to set stock order name.
     * @param name Name of stock order to set.
     */
    public void setStockOrderName(String name){
        this.stockOrderName = name;
    }
    
    /* newItem deve essere String?? */
    public boolean addStockOrderEntry(Ingredient newItem, Double itemQuantity){
        boolean itemAdded = false;
        if(this.orderList.putIfAbsent(newItem, itemQuantity) != null){
            itemAdded = true;
        };
        return itemAdded; 
    }


    public boolean removeStockOrderEntry(String entryToRemove) {
        return  this.orderList.keySet().removeIf(ingr -> ingr.getIngredientName()
                            .toLowerCase().equalsIgnoreCase(entryToRemove));
        
    }
    
    public boolean updateStockOrderEntry(Ingredient entryToUpdate, Double newQuantity) {
        boolean itemUpdated = false;
        if (this.orderList.replace(entryToUpdate, newQuantity) != null){
            itemUpdated = true;
        }
        
        return itemUpdated;
    }

    public HashMap<Ingredient, Double> getStockOrderIngredients() {
        return orderList;
    }

}
