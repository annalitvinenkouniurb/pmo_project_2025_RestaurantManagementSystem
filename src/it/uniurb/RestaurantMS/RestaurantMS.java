/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package it.uniurb.RestaurantMS;

import it.uniurb.RestaurantMS.ingredient.*;
import it.uniurb.RestaurantMS.stockorder.*;
/**
 *
 * @author lucapaolillo
 */
public class RestaurantMS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        IngredientRepository iR = new IngredientRepository();
        StockOrder stockOrder = new StockOrder(1, "Lista");
        Ingredient Pomodoro = new Ingredient(1, "Pomodoro rosso", IngredientUnit.KG);
        Ingredient Latte = new Ingredient(2, "Latte", IngredientUnit.L);


        iR.addItem("Pomodoro", IngredientUnit.KG, 12.3);
        iR.addItem("Luca Paolillo", IngredientUnit.KG, 80);
        iR.addItem("Cipolla", IngredientUnit.PCS, 10);
        iR.addItem("Pomodoro rosso", IngredientUnit.KG, 1);
        
        stockOrder.addStockOrderEntry(Pomodoro, 10.0);
        stockOrder.addStockOrderEntry(Latte, 5.0);

        System.out.println(stockOrder.getStockOrderID());
        System.out.println(stockOrder.getStockOrderName());
        System.out.println(stockOrder.updateStockOrderEntry(Latte, 3.0));
        System.out.println(stockOrder.removeStockOrderEntry("Pomodoro rosso"));
        System.out.println(stockOrder.getStockOrderIngredients());


/*
        System.out.println(iR.getContents());
        System.out.println("");

        
        System.out.println(iR.searchItemByName("pomodoro"));
        
        iR.removeItem("Pomodoro");
        System.out.println("");
        System.out.println(iR.getContents());
*/

        
        /*
        order1.printContents();
        System.out.println("");
        order2.printContents();
        System.out.println("");
        */
        
        
        
        
    }
    
}
