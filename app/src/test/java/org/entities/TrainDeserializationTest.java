package org.entities;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import java.util.Map;

public class TrainDeserializationTest {

    @Test
    public void testTrainDeserialization() throws Exception {
        String json = "{\"train_id\":\"bacs\",\"train_no\":\"12345\",\"seats\":[[0,0,0,0,0,0],[0,0,0,0,0,0],[0,0,0,0,0,0],[0,0,0,0,0,0]],\"station_times\":{\"Bangalore\":\"13:50:00\",\"Jaipur\":\"13:50:00\",\"Delhi\":\"13:50:00\"},\"stations\":[\"Bangalore\",\"Jaipur\",\"Delhi\"],\"train_info\":\"Train ID: bacs Train No: 12345\"}";

        ObjectMapper mapper = new ObjectMapper();
        Train train = mapper.readValue(json, Train.class);

        assertEquals("bacs", train.getTrainId());
        assertEquals("12345", train.getTrainNo());
        assertNotNull(train.getSeats());
        assertEquals(4, train.getSeats().size());
        assertNotNull(train.getStationTimes());
        assertEquals("13:50:00", train.getStationTimes().get("Bangalore"));
        assertNotNull(train.getStations());
        assertTrue(train.getStations().contains("Bangalore"));
    }
}
