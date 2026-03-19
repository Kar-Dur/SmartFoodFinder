package com.example.smartfoodfinder;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Headers;

public interface Szukaj {

    @Headers("User-Agent: SmartFoodFinderApp")
    @GET("/search")
    Call<List<Punkt>> searchPlaces(
            @Query("q") String query,
            @Query("format") String format,
            @Query("limit") int limit
    );
}