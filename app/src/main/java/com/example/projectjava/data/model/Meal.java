package com.example.projectjava.data.model;

import com.google.gson.annotations.SerializedName;

public class Meal {

    @SerializedName("idMeal")
    private String idMeal;

    @SerializedName("strMeal")
    private String strMeal;

    @SerializedName("strMealThumb")
    private String strMealThumb;

    @SerializedName("strArea")
    private String strArea;

    @SerializedName("strInstructions")
    private String strInstructions;

    @SerializedName("strYoutube")
    private String strYoutube;

    // Ingredients (MealDB provides up to 20)
    @SerializedName("strIngredient1") private String ingredient1;
    @SerializedName("strIngredient2") private String ingredient2;
    @SerializedName("strIngredient3") private String ingredient3;
    @SerializedName("strIngredient4") private String ingredient4;
    @SerializedName("strIngredient5") private String ingredient5;
    @SerializedName("strIngredient6") private String ingredient6;
    @SerializedName("strIngredient7") private String ingredient7;
    @SerializedName("strIngredient8") private String ingredient8;
    @SerializedName("strIngredient9") private String ingredient9;
    @SerializedName("strIngredient10") private String ingredient10;

    public String getIdMeal() {
        return idMeal;
    }

    public String getStrMeal() {
        return strMeal;
    }

    public String getStrMealThumb() {
        return strMealThumb;
    }

    public String getStrArea() {
        return strArea;
    }

    public String getStrInstructions() {
        return strInstructions;
    }

    public String getStrYoutube() {
        return strYoutube;
    }

    public String getIngredient1() { return ingredient1; }
    public String getIngredient2() { return ingredient2; }
    public String getIngredient3() { return ingredient3; }
    public String getIngredient4() { return ingredient4; }
    public String getIngredient5() { return ingredient5; }
    public String getIngredient6() { return ingredient6; }
    public String getIngredient7() { return ingredient7; }
    public String getIngredient8() { return ingredient8; }
    public String getIngredient9() { return ingredient9; }
    public String getIngredient10() { return ingredient10; }
}