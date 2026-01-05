package org.entities;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserDeserializationTest {

    @Test
    public void testUserDeserialization() throws Exception {
        String json = "{\"name\":\"Lovepreet Singh\",\"pass\":\"12345\",\"hash_pass\":\"$2a$10$MqonEcizso4Re9iFEMajHOIHCUd5O3Q.XZX779C50ZnC/Hb6mirwW\",\"tickets_booked\":[],\"user_id\":\"abcdefgh\"}";

        ObjectMapper mapper = new ObjectMapper();
        User user = mapper.readValue(json, User.class);

        assertEquals("Lovepreet Singh", user.getName());
        assertEquals("12345", user.getPass());
        assertEquals("$2a$10$MqonEcizso4Re9iFEMajHOIHCUd5O3Q.XZX779C50ZnC/Hb6mirwW", user.getHashPass());
        assertEquals("abcdefgh", user.getUserId());
    }
}
