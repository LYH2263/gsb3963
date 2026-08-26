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

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.verify;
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

    @MockBean
    private StaffMapper staffMapper;

    @MockBean
    private UserMapper userMapper;

    @Test
    void list_returnsHttp200AndCode200() throws Exception {
        Staff staff = new Staff();
        staff.setId(1);
        staff.setName("张三");
        staff.setPhone("13800000000");
        when(staffService.list(any(), any(), any())).thenReturn(List.of(staff));

        mockMvc.perform(get("/api/staff/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("操作成功"))
                .andExpect(jsonPath("$.data[0].name").value("张三"));

        verify(staffService).list(isNull(), isNull(), isNull());
    }
}
