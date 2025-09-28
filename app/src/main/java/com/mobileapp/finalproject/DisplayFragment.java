package com.mobileapp.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.finalproject.databinding.FragmentDisplayBinding;


public class DisplayFragment extends Fragment {
    private FragmentDisplayBinding binding;
    private static double[] sumValues = new double[7];
    private GameViewModel gameViewModel;

    // Updates the text views to what is stored in GameViewModel
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDisplayBinding.inflate(inflater,container, false);
        View view = binding.getRoot();
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);

        //get values from view model
        double[] valuesArr = gameViewModel.getNutritionArr().getValue();

        if (valuesArr != null && valuesArr.length == 7 && valuesArr[0] != 0.0) {
            binding.caloriesAmount.setText("Calories: " + valuesArr[0]);
            binding.totalFatAmount.setText("Total Fat: " + valuesArr[1] + " grams");
            binding.saturatedFatAmount.setText("Saturated Fat: " + valuesArr[2] + " grams");
            binding.carbsAmount.setText("Carbohydrates: " + valuesArr[3] + " grams");
            binding.sugarsAmount.setText("Sugars: " + valuesArr[4] + " grams");
            binding.fiberAmount.setText("Fiber: " + valuesArr[5] + " grams");
            binding.proteinAmount.setText("Protein: " + valuesArr[6] + " grams");
            binding.calorieGoal.setText("Calorie goal: " + gameViewModel.getCalorieGoal());

            if (valuesArr[0] < gameViewModel.getCalorieGoal()) {
                binding.goalMessage.setText(getString(R.string.goalMessageNotEnoughCalories));
            }
            else if (valuesArr[0] < gameViewModel.getCalorieGoal() + 100) {
                binding.goalMessage.setText(getString(R.string.goalMessageGoalReached));
            }
            else {
                binding.goalMessage.setText(getString(R.string.goalMessageTooMuchCalories));
            }
        } else {
            binding.calorieGoal.setText("Calorie goal: " + gameViewModel.getCalorieGoal());
            binding.goalMessage.setText(getString(R.string.goalMessageNotEnoughCalories));
        }

        // Resets all the nutritional values to 0 and updates the text views to display 0 for each value
        binding.resetCaloriesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for (int i = 0; i < 7; i++){
                    sumValues[i] = 0;
                }
                gameViewModel.setNutritionArr(sumValues);
                binding.caloriesAmount.setText(getString(R.string.calories_placeholder));
                binding.totalFatAmount.setText(getString(R.string.total_fat_placeholder));
                binding.saturatedFatAmount.setText(getString(R.string.sat_fat_placeholder));
                binding.carbsAmount.setText(getString(R.string.carbs_placeholder));
                binding.sugarsAmount.setText(getString(R.string.sugars_placeholder));
                binding.fiberAmount.setText(getString(R.string.fiber_placeholder));
                binding.proteinAmount.setText(getString(R.string.protein_placeholder));
                binding.goalMessage.setText(getString(R.string.goalMessageNotEnoughCalories));
            }
        });
        return view;
    }
}