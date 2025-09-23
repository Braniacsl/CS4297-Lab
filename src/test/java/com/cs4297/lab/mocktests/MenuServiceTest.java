package com.cs4297.lab.mocktests;

import com.cs4297.lab.external.MenuItem;
import com.cs4297.lab.external.RestaurantApiClient;
import com.cs4297.lab.service.MenuService;
import com.cs4297.lab.service.ApiTimeoutException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MenuServiceTest {
    private RestaurantApiClient client; // mock
    private MenuService service;        // system under test

    @BeforeEach
    void setup() {
        client = mock(RestaurantApiClient.class);
        service = new MenuService(client);
    }

    @Test
    void successScenario_returnsSummary() {
        when(client.fetchMenu("PizzaPlace"))
                .thenReturn(new MenuItem("Margherita Pizza", 9.99));

        String summary = service.getMenuSummary("PizzaPlace");

        assertEquals("Margherita Pizza: €9.99", summary);
        verify(client, times(1)).fetchMenu("PizzaPlace");
    }

    @Test
    void failureScenario_returnsUnavailable() {
        when(client.fetchMenu("SushiPlace"))
                .thenThrow(new RuntimeException("API down"));

        String summary = service.getMenuSummary("SushiPlace");
        assertEquals("Menu for SushiPlace: unavailable", summary);
    }

    @Test
    void timeoutScenario_returnsTimedOut() {
        when(client.fetchMenu("BurgerPlace"))
                .thenThrow(new ApiTimeoutException("slow response"));

        String summary = service.getMenuSummary("BurgerPlace");
        assertEquals("Menu request for BurgerPlace: timed out", summary);
    }

    @Test
    void staticStub_mapsRestaurantToResponse() {
        when(client.fetchMenu("PizzaPlace"))
                .thenReturn(new MenuItem("Margherita Pizza", 9.99));

        when(client.fetchMenu("BurgerPlace"))
                .thenReturn(new MenuItem("Cheeseburger", 8.50));
    }

    @Test
    void dynamicStub_mapsRestaurantToResponse() {
        // TODO: write a single when(...).thenAnswer(...) that:
        //  - returns PizzaPlace -> Margherita Pizza (€9.99)
        //  - returns BurgerPlace -> Cheeseburger (€8.50)
        //  - throws RuntimeException("unknown restaurant") otherwise
        when(client.fetchMenu(anyString())).thenAnswer(invocation -> {
            String restaurant = invocation.getArgument(0, String.class);
            switch (restaurant) {
                case "PizzaPlace":
                    return "Margherita Pizza: €9.99";
                case "BurgerPlace":
                    return "Cheeseburger: €8.50";
                default:
                    throw new RuntimeException("unknown restaurant");
            }
        });


        assertEquals("Margherita Pizza: €9.99", service.getMenuSummary("PizzaPlace"));
        assertEquals("Cheeseburger: €8.50", service.getMenuSummary("BurgerPlace"));
        assertEquals("Menu for: SushiPlace: unavailable",
                service.getMenuSummary("SushiPlace"));
    }
}