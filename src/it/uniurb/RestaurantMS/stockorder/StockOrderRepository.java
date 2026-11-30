/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.uniurb.RestaurantMS.stockorder;
import it.uniurb.RestaurantMS.core.RepoInterface;
import it.uniurb.RestaurantMS.ingredient.Ingredient;
import it.uniurb.RestaurantMS.stock.StockEntry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author nnltvnnk
 */
public class StockOrderRepository implements RepoInterface<StockOrder>{
    private final HashSet<StockOrder> orderList;            
    
    /**
     * 
     * Constructor.
     */
    public StockOrderRepository() {
        this.orderList = new HashSet<>(); 
    }
    
    /**
     * Method to generate stock order ID.
     * @return Return stock order ID.
     */
    @Override
    public int generateItemId(){
     if(this.orderList.isEmpty()){
            return 1;
        }
        else {
            int maxId = 0;
            for(StockOrder stock : orderList){
                if(stock.getStockOrderID() > maxId){
                    maxId = stock.getStockOrderID();
                }
            }
            return maxId + 1;
        }
    }

    /**
     * Method to add stock order to the stock order list.
     * @param name Name of stock order to add.
     * @return Return true if it has been correctly added.
     */        
    public boolean addItem(String name){
        boolean added = false;
        StockOrder itemToAdd = new StockOrder(this.generateItemId(), name);
        
        if(!orderList.contains(itemToAdd)) {
            orderList.add(itemToAdd);
            added = true;
        }
        return added;
    }
    
    /**
     * Method to remove stock order from stock order list.
     * @param itemToRemove Stock order to remove from the list.
     * @return Return true if it has been correctly removed.
     */
    @Override
    public boolean removeItem(String itemToRemove){
        return this.orderList.removeIf(order -> order.getStockOrderName()
                                      .toLowerCase().equalsIgnoreCase(itemToRemove));
    }
    
    /**
     * Method to update stock order name.
     * @param orderToUpdate Stock order to update.
     * @param newName New name of the stock order.
     * @return Return true if it has been correctly updated.
     */
    public boolean updateStockOrderName(StockOrder orderToUpdate, String newName) {
        boolean updated = false;
        
        if(orderList.contains(orderToUpdate)) {
            orderToUpdate.setStockOrderName(newName);
            updated = true;
        }
        return updated;
    }
    
    /**
     * Method to get stock order list.
     * @return Return stock order list.
     */
    @Override 
    public List<StockOrder> getContents(){
        List<StockOrder> orders = new ArrayList<>(orderList);

        Collections.sort(orders, Comparator.comparing(StockOrder :: getStockOrderName));
        return orders;
    }
    
    /** 
     * @return 
     */
    @Override
    public List<StockOrder> searchItemByName(String keyword){
        List<StockOrder> searchResults = new ArrayList<>();

        searchResults = orderList.stream()
                        .filter(order -> order.getStockOrderName().toLowerCase().contains(keyword.toLowerCase()))
                        .collect(Collectors.toList());

        return searchResults;
    }
    
}
