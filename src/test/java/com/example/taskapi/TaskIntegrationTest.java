package com.example.taskapi;

import com.example.taskapi.dto.TaskDtos.TaskRequest;
import com.example.taskapi.model.Task;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TaskIntegrationTest {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate restTemplate;

    @Autowired
    ObjectMapper mapper;

    @Test
    void create_then_get() {
        String base = "http://localhost:" + port + "/api/tasks";
        TaskRequest req = new TaskRequest();
        req.setTitle("Int Test");
        req.setStatus(Task.Status.TODO);
        req.setPriority(Task.Priority.MEDIUM);

        ResponseEntity<String> resp = restTemplate.postForEntity(base, req, String.class);
        assertEquals(HttpStatus.CREATED, resp.getStatusCode());

        try {
            Map<String, Object> body = mapper.readValue(resp.getBody(), new TypeReference<Map<String,Object>>(){});
            Integer id = (Integer) body.get("id");
            ResponseEntity<String> getResp = restTemplate.getForEntity(base + "/" + id, String.class);
            assertEquals(HttpStatus.OK, getResp.getStatusCode());
        } catch (Exception e) {
            fail(e);
        }
    }
}
