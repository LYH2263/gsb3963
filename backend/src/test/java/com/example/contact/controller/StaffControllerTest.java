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

import java.util.Arrays;
import java.util.List;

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
    void list_shouldReturnHttp200AndCode200() throws Exception {
        Staff staff1 = new Staff();
        staff1.setId(1);
        staff1.setName("张三");
        staff1.setPhone("13800138000");

        Staff staff2 = new Staff();
        staff2.setId(2);
        staff2.setName("李四");
        staff2.setPhone("13900139000");

        List<Staff> staffList = Arrays.asList(staff1, staff2);

        when(staffService.list(null, null, null)).thenReturn(staffList);

        mockMvc.perform(get("/api/staff/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200));
    }
}
