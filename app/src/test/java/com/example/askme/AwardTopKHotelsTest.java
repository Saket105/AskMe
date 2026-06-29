package com.example.askme;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class AwardTopKHotelsTest {

    @Test
    public void example_topTwoHotels() {
        String positive = "breakfast beach citycenter location metro view staff price";
        String negative = "not";
        int[] hotelIds = {1, 2, 1, 1, 2};
        String[] reviews = {
                "This hotel has a nice view of the citycenter. The location is perfect.",
                "The breakfast is ok. Regarding location, it is quite far from citycenter but price is cheap so it is worth.",
                "Location is excellent, 5 minutes from citycenter. There is also a metro station very close to the hotel.",
                "They said I couldn't take my dog and there were other guests with dogs! That is not fair.",
                "Very friendly staff and good cost-benefit ratio. Its location is a bit far from citycenter."
        };

        List<Integer> result = AwardTopKHotels.awardTopKHotels(
                positive, negative, hotelIds, reviews, 2);

        assertEquals(Arrays.asList(2, 1), result);
    }

    @Test
    public void tieBreakByLowerHotelId() {
        String positive = "good";
        String negative = "";
        int[] hotelIds = {3, 1, 2};
        String[] reviews = {
                "good place",
                "good place",
                "good place"
        };

        List<Integer> result = AwardTopKHotels.awardTopKHotels(
                positive, negative, hotelIds, reviews, 3);

        assertEquals(Arrays.asList(1, 2, 3), result);
    }
}
