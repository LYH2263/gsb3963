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

/**
 * StaffController 接口测试：使用 @WebMvcTest + MockMvc，Mock StaffService。
 * 额外 Mock StaffMapper / UserMapper 以替换 Application 上 @MapperScan 注册的
 * Mapper Bean，从而避免其去构建 sqlSessionFactory 连接真实 MySQL。
 */
@WebMvcTest(StaffController.class)
class StaffControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StaffService staffService;

    @MockBean
    private StaffMapper staffMapper;

    @MockBean
    private UserMapper userMapper;

    /** 用例：GET /api/staff/list 返回 HTTP 200，响应 JSON 中 code 为 200。 */
    @Test
    void listStaff_shouldReturn200AndCode200() throws Exception {
        when(staffService.list(any(), any(), any()))
                .thenReturn(Collections.singletonList(new Staff()));

        mockMvc.perform(get("/api/staff/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }
}
