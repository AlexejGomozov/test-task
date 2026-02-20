package com.example.testtask;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    // MockMvc позволяет тестировать REST без запуска реального сервера
    @jakarta.annotation.Resource
    private MockMvc mvc;

    // Мокаем сервис, чтобы тест не зависел от БД/планировщика
    @MockBean
    private TaskService service;

    @Test
    void postTasks_returnsId() throws Exception {
        UUID id = UUID.fromString("11111111-1111-1111-1111-111111111111");
        when(service.create(Language.RU, "Привет мир")).thenReturn(id);

        // Проверяем, что POST /tasks отдаёт JSON с id
        mvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"language":"RU","text":"Привет мир"}
                                """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void getTasks_returnsTask() throws Exception {
        UUID id = UUID.fromString("22222222-2222-2222-2222-222222222222");
        when(service.get(id)).thenReturn(new GetTaskResponse(id, TaskStatus.DONE, "Hello world", null));

        // Проверяем, что GET /tasks/{id} отдаёт статус и результат
        mvc.perform(get("/tasks/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.status").value("DONE"))
                .andExpect(jsonPath("$.correctedText").value("Hello world"));
    }
}
