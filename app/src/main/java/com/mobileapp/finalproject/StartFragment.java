package com.mobileapp.finalproject;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.mobileapp.finalproject.databinding.FragmentStartBinding;


public class StartFragment extends Fragment {
    private FragmentStartBinding binding;
    private GameViewModel gameViewModel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentStartBinding.inflate(inflater, container, false);
        View view = binding.getRoot();
        gameViewModel = new ViewModelProvider(requireActivity()).get(GameViewModel.class);

        // Navigates to UserInfoFragment
        binding.beginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(view).navigate(R.id.action_startFragment_to_userInfoFragment);
            }
        });

        // Navigates to MealInputFragment and sets the calorie goal to a default value (1848)
        binding.skipToMealButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                gameViewModel.setCalorieGoal(1848);

                // Bundle here might not necessary, but leaving it in case
                Bundle defaultValue = new Bundle();
                defaultValue.putInt("Calories", 1848);
                Navigation.findNavController(view).navigate(R.id.action_startFragment_to_mealInputFragment,
                        defaultValue);
            }
        });
        return view;
    }
}