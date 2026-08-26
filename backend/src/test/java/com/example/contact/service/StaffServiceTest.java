package com.example.contact.service;

import com.example.contact.entity.Staff;
import com.example.contact.mapper.StaffMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StaffServiceTest {

    @Mock
    private StaffMapper staffMapper;

    @InjectMocks
    private StaffService staffService;

    @Test
    void save_shouldReturnFalse_whenNameIsEmpty() {
        Staff staff = new Staff();
        staff.setName("");
        staff.setPhone("13800138000");

        boolean result = staffService.save(staff);

        assertFalse(result);
        verify(staffMapper, never()).insert(any(Staff.class));
        verify(staffMapper, never()).updateById(any(Staff.class));
    }

    @Test
    void save_shouldReturnTrue_whenValidNewStaffAndMapperSucceeds() {
        Staff staff = new Staff();
        staff.setName("张三");
        staff.setPhone("13800138000");
        staff.setId(null);

        when(staffMapper.insert(staff)).thenReturn(1);

        boolean result = staffService.save(staff);

        assertTrue(result);
        verify(staffMapper, times(1)).insert(staff);
        verify(staffMapper, never()).updateById(any(Staff.class));
    }

    @Test
    void list_shouldReturnListFromMapper() {
        Staff staff1 = new Staff();
        staff1.setId(1);
        staff1.setName("张三");
        staff1.setPhone("13800138000");

        Staff staff2 = new Staff();
        staff2.setId(2);
        staff2.setName("李四");
        staff2.setPhone("13900139000");

        List<Staff> expectedList = Arrays.asList(staff1, staff2);

        when(staffMapper.selectList(any())).thenReturn(expectedList);

        List<Staff> result = staffService.list(null, null, null);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("张三", result.get(0).getName());
        assertEquals("李四", result.get(1).getName());
        verify(staffMapper, times(1)).selectList(any());
    }
}
