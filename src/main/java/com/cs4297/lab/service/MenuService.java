package com.cs4297.lab.service;

import com.cs4297.lab.external.MenuItem;
import com.cs4297.lab.external.RestaurantApiClient;

public class MenuService {
    private final RestaurantApiClient client;

    public MenuService(RestaurantApiClient client) {
        this.client = client;
    }

    public String getMenuSummary(String restaurant) {
        try {
            MenuItem top = client.fetchMenu(restaurant);
            return top.name() + ": €" + String.format("%.2f", top.price());
        } catch (ApiTimeoutException e) {
            return "Menu request for " + restaurant + ": timed out";
        } catch (RuntimeException e) {
            return "Menu for " + restaurant + ": unavailable";
        }
    }
}