// This file is used to store data accessed in other java files, such
// as the foods array and to keep track of the nutritional values of
// foods the user inputs

package com.mobileapp.finalproject;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class GameViewModel extends ViewModel {

    private int calorieGoal = 0;
    private MutableLiveData<double[]> nutritionArr = new MutableLiveData<>();

    public void setCalorieGoal(int cal) {
        this.calorieGoal = cal;
    }

    public int getCalorieGoal() {
        return this.calorieGoal;
    }

    public void setNutritionArr(double[] values){
        nutritionArr.setValue(values);
    }

    public LiveData<double[]> getNutritionArr(){
        return nutritionArr;
    }

    String[] foods = {
            "Apple", "Banana", "Orange", "Grapes (1 cup)", "Peach",
            "Carrot", "Avocado", "Mango", "Pasta (1 cup)", "Rice (1 cup)",
            "Egg", "Chicken Wing", "Steak", "Ground Beef", "Cheese Slice",
            "White Bread", "Whole Wheat Bread", "Pizza Slice", "Hot Dog", "Sausage Link",
            "Quaker Oats", "Milk (1/2 cup)", "Pretzels (1 oz)", "Orange Juice", "Apple Juice",
            "Eggo Waffle", "Eggo Pancake", "Lasagna", "Baked Pretzel", "Ice Cream (1/2 cup)",
            "Ice Cream Cone", "Butter (1/2 tbsp)", "Hamburger (McDonald's)", "Big Mac (McDonald's)",
            "Chicken Nuggets x4 (McDonald's)", "Medium Fries (McDonald's)", "Chicken Sandwich (Chick-Fil-A)",
            "Grilled Chicken Sandwich (Chick-Fil-A)", "Chicken nuggets x8 (Chick-Fil-A)",
            "Grilled Chicken Nuggets (Chick-Fil-A)", "Chicken strips x3 (Chick-Fil-A)",
            "Chicken biscuit (Chick-Fil-A)", "Medium Fries (Chick-Fil-A)", "Taco (Taco Bell)",
            "Burrito (Taco Bell)", "BLT (Five Guys)", "Donut, Frosted (Dunkin')",
            "Plain Croissant (Dunkin')", "English Muffin (Dunkin')", "Plain Bagel (Dunkin')"
    };

    String[] nutritionCategories = {
            "Calories", "Total Fat (g)", "Saturated Fat (g)", "Carbohydrates (g)",
            "Sugars (g)", "Fiber (g)", "Protein (g)"
    };

    Double[][] nutritionValues = {
            {95.0, 0.3, 0.1, 25.0, 19.0, 4.0, 0.4}, // Apple
            {105.0, 0.4, 0.1, 27.0, 14.0, 3.0, 1.3}, // Banana
            {45.0, 0.1, 0.0, 11.0, 9.0, 2.3, 1.0}, // Orange
            {62.0, 0.3, 0.1, 16.0, 15.0, 1.0, 0.6}, // Grapes (1 cup)
            {68.0, 0.4, 0.0, 17.0, 15.0, 2.6, 1.6}, // Peach
            {25.0, 0.1, 0.0, 6.0, 2.9, 1.7, 0.6}, // Carrot
            {322.0, 29.0, 4.3, 17.0, 1.2, 13.0, 4.0}, // Avocado
            {201.0, 1.3, 0.3, 50.0, 46.0, 5.0, 2.8}, // Mango
            {221.0, 1.3, 0.3, 43.0, 0.8, 2.5, 8.1}, // Pasta (1 cup)
            {205.0, 0.4, 0.1, 45.0, 0.1, 0.6, 4.3}, // Rice (1 cup)
            {72.0, 4.8, 1.6, 0.4, 0.2, 0.0, 6.3}, // Egg
            {88.0, 6.5, 2.3, 2.6, 0.1, 0.1, 4.5}, // Chicken wing
            {614.0, 41.0, 16.0, 0.0, 0.0, 0.0, 58.0}, // Steak
            {273.0, 17.7, 6.5, 0.0, 0.0, 0.0, 27.4}, // Ground beef (100g)
            {62.0, 4.5, 2.7, 1.8, 1.2, 0.0, 3.4}, // Cheese slice
            {79.0, 1.0, 0.2, 15.0, 1.5, 0.8, 2.7}, // White bread
            {81.0, 1.1, 0.2, 14.0, 1.4, 1.9, 4.0}, // Whole wheat bread
            {285.0, 10.0, 4.8, 36.0, 3.8, 2.5, 12.0}, // Pizza slice
            {316.0, 16.0, 6.0, 31.0, 6.6, 1.4, 11.0}, // Hot dog
            {75.0, 6.3, 2.0, 0.3, 0.3, 0.0, 4.3}, // Sausage link
            {150.0, 3.0, 0.5, 27.0, 1.0, 4.0, 5.0}, // Quaker oats
            {120.0, 4.8, 2.9, 11.4, 12.5, 0.0, 8.0}, // Milk (1/2 cup)
            {108.0, 0.7, 0.1, 23.0, 0.8, 0.9, 2.9}, // Pretzels (1 oz)
            {110.0, 0.0, 0.0, 27.0, 24.0, 0.0, 0.0}, // Orange juice
            {140.0, 0.0, 0.0, 35.0, 31.0, 0.0, 0.0}, // Apple juice
            {90.0, 2.5, 0.5, 15.0, 2.0, 0.0, 2.0}, // Eggo waffle
            {83.0, 3.0, 0.3, 13.0, 3.3, 0.0, 1.7}, // Eggo pancake
            {270.0, 9.0, 4.5, 29.0, 5.0, 2.0, 17.0}, // Lasagna
            {160.0, 0.0, 0.0, 33.0, 0.0, 1.0, 5.0}, // Baked pretzel
            {137.0, 7.0, 4.5, 16.0, 14.0, 0.5, 2.3}, // Ice cream (1/2 cup)
            {121.0, 2.0, 0.4, 23.0, 1.7, 0.9, 2.3}, // Ice cream cone
            {102.0, 12.0, 7.3, 0.0, 0.0, 0.0, 0.1}, // 1/2 tbsp butter
            {250.0, 9.0, 3.5, 30.0, 5.0, 1.0, 12.0}, // Hamburger (McDonald's)
            {563.0, 33.0, 8.0, 44.0, 9.0, 3.5, 26.0}, // Big Mac (McDonald's)
            {170.0, 10.0, 1.5, 10.0, 0.0, 0.0, 9.0}, // Chicken nuggets x4 (McDonald's)
            {320.0, 15.0, 2.0, 43.0, 0.0, 4.0, 5.0}, // Medium fries (McDonald's)
            {440.0, 18.0, 4.0, 41.0, 6.0, 1.0, 29.0}, // Chicken sandwich (Chick-Fil-A)
            {390.0, 12.0, 2.0, 44.0, 12.0, 3.0, 28.0}, // Grilled chicken sandwich (Chick-Fil-A)
            {250.0, 11.0, 2.0, 11.0, 1.0, 0.0, 27.0}, // Chicken nuggets x8 (Chick-Fil-A)
            {130.0, 3.0, 0.0, 1.0, 1.0, 0.0, 25.0}, // Grilled chicken nuggets x8 (Chick-Fil-A)
            {310.0, 14.0, 2.0, 16.0, 2.0, 0.0, 29.0}, // Chicken strips x3 (Chick-Fil-A)
            {460.0, 23.0, 8.0, 45.0, 6.0, 2.0, 19.0}, // Chicken biscuit (Chick-Fil-A)
            {420.0, 24.0, 4.0, 45.0, 1.0, 5.0, 5.0}, // Medium fries (Chick-Fil-A)
            {350.0, 17.0, 5.0, 37.0, 3.0, 7.0, 13.0}, // Taco (Taco Bell)
            {520.0, 24.0, 8.0, 60.0, 5.0, 8.0, 17.0}, // Burrito (Taco Bell)
            {530.0, 34.0, 12.0, 42.0, 10.0, 3.0, 16.0}, // BLT (Five Guys)
            {270.0, 12.0, 5.0, 37.0, 16.0, 1.0, 4.0}, // Donut, frosted (Dunkin')
            {340.0, 14.0, 9.0, 32.0, 2.0, 1.0, 5.0}, // Plain croissant (Dunkin')
            {190.0, 2.0, 0.0, 35.0, 3.0, 1.0, 6.0}, // English muffin (Dunkin')
            {300.0, 1.0, 0.0, 64.0, 7.0, 4.0, 11.0} // Plain bagel (Dunkin')
    };
}
