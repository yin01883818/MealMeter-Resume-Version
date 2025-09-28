/***********************************************
Authors: Aneesh Bathey, Jack Fallon, Sarah Toth, Sean Yin
Date: 12/10/24
Purpose: This program, Meal Meter, allows users to easily track their diet-related goals 
and make progress on these goals, through logging the users' daily meals and their nutrients,
and calculating the users' calorie goal based on their personal information and their goal.
What Learned: More than anything, this project has taught us how to communicate and collaborate
in a group setting effectively, using tools like Discord and GitHub to communicate and divide
responsibilities, and easily share code.
Sources of Help: Used this article: https://www.medicinenet.com/how_to_calculate_calorie_deficit_for_weight_loss/article.htm
to calculate users' calorie goals.
Time Spent (Hours): 25 hours
***********************************************/

/*
Mobile App Development I -- COMP.4630 Honor Statement
The practice of good ethical behavior is essential for maintaining
good order in the classroom, providing an enriching learning
experience for students, and training as a practicing computing
professional upon graduation. This practice is manifested in the
University's Academic Integrity policy. Students are expected to
strictly avoid academic dishonesty and adhere to the Academic
Integrity policy as outlined in the course catalog. Violations
will be dealt with as outlined therein. All programming assignments
in this class are to be done by the student alone unless otherwise
specified. No outside help is permitted except the instructor and
approved tutors.
I certify that the work submitted with this assignment is mine and
was generated in a manner consistent with this document, the course
academic policy on the course website on Blackboard, and the UMass
Lowell academic code.
Date: 12/10/2024
Name: Aneesh Bathey, Jack Fallon, Sarah Toth, Sean Yin
*/

package com.mobileapp.finalproject;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;

import com.google.android.material.appbar.MaterialToolbar;
import com.mobileapp.finalproject.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        //top toolbar code
        MaterialToolbar toolbar = binding.toolbar;
        setSupportActionBar(toolbar);

        //code for 'up' button
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        NavController navController = navHostFragment.getNavController();

        AppBarConfiguration.Builder builder = new AppBarConfiguration.Builder(navController.getGraph());
        AppBarConfiguration appBarConfiguration = builder.build();
        NavigationUI.setupWithNavController(toolbar, navController, appBarConfiguration);

        /*
        code for bottom nav menu (we decided to remove this due to issues)
        BottomNavigationView bottomNavigationView = binding.bottomNav;
        NavigationUI.setupWithNavController(bottomNavigationView, navController);
         */
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar, menu);
        return super.onCreateOptionsMenu(menu);
    }
}
