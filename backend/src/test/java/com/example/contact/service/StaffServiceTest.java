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
    void save_withBlankName_returnsFalse() {
        Staff staff = new Staff();
        staff.setName("");
        staff.setPhone("13800000000");

        boolean result = staffService.save(staff);

        assertFalse(result);
        verify(staffMapper, never()).insert(any(Staff.class));
        verify(staffMapper, never()).updateById(any(Staff.class));
    }

    @Test
    void save_withValidNewStaff_returnsTrue() {
        Staff staff = new Staff();
        staff.setId(null);
        staff.setName("张三");
        staff.setPhone("13800000000");
        when(staffMapper.insert(any(Staff.class))).thenReturn(1);

        boolean result = staffService.save(staff);

        assertTrue(result);
        verify(staffMapper, times(1)).insert(any(Staff.class));
    }

    @Test
    void list_returnsMapperResult() {
        Staff s1 = new Staff();
        s1.setId(1);
        s1.setName("张三");
        s1.setPhone("13800000000");
        Staff s2 = new Staff();
        s2.setId(2);
        s2.setName("李四");
        s2.setPhone("13900000000");
        List<Staff> expected = Arrays.asList(s1, s2);
        when(staffMapper.selectList(any())).thenReturn(expected);

        List<Staff> actual = staffService.list(null, null, null);

        assertEquals(expected, actual);
        verify(staffMapper, times(1)).selectList(any());
    }
}
