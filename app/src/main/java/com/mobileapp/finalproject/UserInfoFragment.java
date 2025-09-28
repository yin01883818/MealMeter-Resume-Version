package com.mobileapp.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.mobileapp.finalproject.databinding.FragmentUserInfoBinding;


public class UserInfoFragment extends Fragment {
    private FragmentUserInfoBinding binding;
    private GameViewModel gameViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentUserInfoBinding.inflate(inflater, container, false);
        View view = binding.getRoot();
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);

        // Skips to the meal input fragment (calories is set to a default value, 1848)
        binding.ContinueToMealInputButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundleToPass = new Bundle();

                if (gameViewModel.getCalorieGoal() < 1) {
                    gameViewModel.setCalorieGoal(1848); // Default value
                }

                bundleToPass.putInt("Calories", gameViewModel.getCalorieGoal());
                Navigation.findNavController(view).navigate(R.id.action_userInfoFragment_to_mealInputFragment, bundleToPass);
            }
        });

        // Calculates the amount of calories a user needs based on their input
        binding.calculateCalories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int feet;

                try {
                    feet = Integer.parseInt(binding.feetEditTextNumber.getText().toString());
                } catch (NumberFormatException e) {
                    feet = 5;
                }

                int inches;

                try {
                    inches = Integer.parseInt(binding.inchesEditTextNumber.getText().toString());
                } catch (NumberFormatException e) {
                    inches = 8;
                }

                int totalInches = (feet * 12) + inches;

                int pounds;

                try {
                    pounds = Integer.parseInt(binding.poundsEditTextNumber.getText().toString());
                } catch (NumberFormatException e) {
                    pounds = 150;
                }

                int age;

                try {
                    age = Integer.parseInt(binding.yearsEditTextNumber.getText().toString());
                } catch (NumberFormatException e) {
                    age = 35;
                }

                String activityLevel = binding.activityLevelMenu.getSelectedItem().toString();
                String gender;
                String goal;

                RadioGroup radioGroup = binding.radioGroup;

                int selectedId = radioGroup.getCheckedRadioButtonId();

                if (selectedId != -1) {
                    RadioButton selectedRadioButton = view.findViewById(selectedId);
                    gender = selectedRadioButton.getText().toString();
                }
                else {
                    gender = "Prefer not to say";
                }

                RadioGroup radioGroup2 = binding.radioGroup2;

                int selectedId2 = radioGroup2.getCheckedRadioButtonId();

                if (selectedId2 != -1) {
                    RadioButton selectedRadioButton = view.findViewById(selectedId2);
                    goal = selectedRadioButton.getText().toString();
                    Log.d("Button", goal);
                }
                else {
                    goal = "Maintain";
                }

                double tdeeMultiplier = 1.375; // Default: Light Exercise

                if (activityLevel.equals("No Exercise")) {
                    tdeeMultiplier = 1.2;
                }
                else if (activityLevel.equals("Moderate Exercise")) {
                    tdeeMultiplier = 1.55;
                }
                else if (activityLevel.equals("Heavy Exercise")) {
                    tdeeMultiplier = 1.8;
                }

                double maleBMR = 66 + (6.23 * pounds) + (12.7 * totalInches) - (6.8 * age);
                double femaleBMR = 655 + (4.3 * pounds) + (4.7 * totalInches) - (4.7 * age);
                double bmr;

                if (gender.equals("Male")) {
                    bmr = maleBMR;
                }
                else if (gender.equals("Female")) {
                    bmr = femaleBMR;
                }
                else { // Take the average of male and female
                    bmr = (maleBMR + femaleBMR) / 2;
                }

                int caloriesNeeded = (int) (bmr * tdeeMultiplier);

                if (goal.equals("Gain Weight")) {
                    caloriesNeeded += 250;
                }
                else if (goal.equals("Lose Weight")) {
                    caloriesNeeded -= 250;
                }

                gameViewModel.setCalorieGoal(caloriesNeeded);
                binding.calculatedCalories.setText("Calories needed: " + caloriesNeeded);
            }
        });

        return view;
    }
}