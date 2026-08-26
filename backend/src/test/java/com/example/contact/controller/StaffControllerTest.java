package com.example.contact.controller;

import com.example.contact.entity.Staff;
import com.example.contact.mapper.StaffMapper;
import com.example.contact.mapper.UserMapper;
import com.example.contact.service.StaffService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StaffController.class)
class StaffControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StaffService staffService;

    // Application 上的 @MapperScan 会在 @WebMvcTest 中注册 Mapper Bean，此处替换为 Mock 以避免连接数据库
    @MockBean
    private StaffMapper staffMapper;

    @MockBean
    private UserMapper userMapper;

    @Test
    void list_returnsHttp200AndCode200() throws Exception {
        when(staffService.list(any(), any(), any())).thenReturn(Collections.singletonList(new Staff()));

        mockMvc.perform(get("/api/staff/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }
}
