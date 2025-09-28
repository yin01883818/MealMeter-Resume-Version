package com.mobileapp.finalproject;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.mobileapp.finalproject.databinding.FragmentMealInputBinding;

import java.math.BigDecimal;
import java.util.Locale;

public class MealInputFragment extends Fragment {
    private FragmentMealInputBinding binding;
    private GameViewModel gameViewModel;

    // Removes parentheses in a string
    public static String removeParentheses(String inputString) {
        return inputString.replaceAll("\\s*\\(.*?\\)", "");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMealInputBinding.inflate(inflater, container,false);
        View view = binding.getRoot();
        Bundle mealInputFragment = this.getArguments();
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);
        Bundle bundleToPass = new Bundle();

        // Adds nutritional values to the array in GameViewModel for the food values inputted
        binding.continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //null check to prevent crashes
                if (mealInputFragment == null){
                    Navigation.findNavController(view).navigate(R.id.action_mealInputFragment_to_displayFragment);
                    return;
                }
                //check if any of the values are empty to prevent crashes
                String[] inputStrings = {
                        binding.calorieInput.getText().toString().trim(),
                        binding.totalFatInputArea.getText().toString().trim(),
                        binding.saturatedFatInput.getText().toString().trim(),
                        binding.carbohydratesInput.getText().toString().trim(),
                        binding.sugarsInput.getText().toString().trim(),
                        binding.fiberInput.getText().toString().trim(),
                        binding.proteinInput.getText().toString().trim()
                };
                for (int i = 0; i < 7; i++){
                    if (inputStrings[i].isEmpty()){  //check for empty values, treat them as zero
                        inputStrings[i] = "0";
                    }
                    if (Double.parseDouble(inputStrings[i]) < 0){  //check for negative values, treat as zero and prompt user to fix input
                        inputStrings[i] = "0";
                        Toast.makeText(getContext(), "Please enter a valid value", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                //check for previously submitted meals
                BigDecimal[] curValues = new BigDecimal[7];
                if (gameViewModel.getNutritionArr().getValue() != null){
                    for (int i = 0; i < 7; i++){
                        curValues[i] = BigDecimal.valueOf(gameViewModel.getNutritionArr().getValue()[i]);
                    }
                }
                else {  //if no meals were submitted, all nutritional values start at 0
                    for (int i = 0; i < 7; i++){
                        curValues[i] = BigDecimal.ZERO;
                    }
                }
                //convert input strings to BigDecimal rounded to 3 decimal places
                BigDecimal[] inputValues = new BigDecimal[7];
                for (int i = 0; i < 7; i++){
                    inputValues[i] = new BigDecimal(inputStrings[i]).setScale(3, BigDecimal.ROUND_FLOOR);
                }
                //sum values
                double[] summedValues = new double[7];
                for (int i = 0; i < 7; i++){
                    summedValues[i] = curValues[i].add(inputValues[i]).setScale(3, BigDecimal.ROUND_FLOOR).doubleValue();
                }

                gameViewModel.setNutritionArr(summedValues);
                //gameViewModel.setCalorieGoal(mealInputFragment.getInt("Calories"));
                Navigation.findNavController(view).navigate(R.id.action_mealInputFragment_to_displayFragment, bundleToPass);
            }
        });

        // Searches for a food in the preset array of common foods
        binding.searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String inputtedText = binding.mealInput.getText().toString().toLowerCase();
                int foodIndex = -1;

                for (int i = 0; i < gameViewModel.foods.length; i++) {
                    if (removeParentheses(gameViewModel.foods[i].toLowerCase()).equals(inputtedText) || gameViewModel.foods[i].toLowerCase().equals(inputtedText)) {
                        foodIndex = i;
                        break;
                    }
                }

                if (foodIndex != -1) {
                    binding.foodSearchResultText.setText(getString(R.string.foodFound));
                    binding.foodSearchResultText.setTextColor(Color.parseColor("#00FF00"));
                    binding.foodNameInput.setText(gameViewModel.foods[foodIndex]);

                    String calorieValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][0]);
                    binding.calorieInput.setText(calorieValue);

                    String fatValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][1]);
                    binding.totalFatInputArea.setText(fatValue);

                    String saturatedFatValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][2]);
                    binding.saturatedFatInput.setText(saturatedFatValue);

                    String carbsValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][3]);
                    binding.carbohydratesInput.setText(carbsValue);

                    String sugarsValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][4]);
                    binding.sugarsInput.setText(sugarsValue);

                    String fiberValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][5]);
                    binding.fiberInput.setText(fiberValue);

                    String proteinValue = String.format(Locale.getDefault(), "%.1f", gameViewModel.nutritionValues[foodIndex][6]);
                    binding.proteinInput.setText(proteinValue);
                }
                else {
                    binding.foodSearchResultText.setText(getString(R.string.foodNotFound));
                    binding.foodSearchResultText.setTextColor(Color.parseColor("#FF0000"));
                }
            }
        });

        // Clears the input fields
        binding.resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //reset all text input values
                binding.calorieInput.setText("");
                binding.totalFatInputArea.setText("");
                binding.saturatedFatInput.setText("");
                binding.carbohydratesInput.setText("");
                binding.sugarsInput.setText("");
                binding.fiberInput.setText("");
                binding.proteinInput.setText("");
                binding.foodNameInput.setText("");
                binding.mealInput.setText("");
            }
        });
        return view;
    }
}