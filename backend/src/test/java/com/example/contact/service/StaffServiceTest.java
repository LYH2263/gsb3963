package com.example.contact.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.contact.entity.Staff;
import com.example.contact.mapper.StaffMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StaffServiceTest {

    @Mock
    private StaffMapper staffMapper;

    @InjectMocks
    private StaffService staffService;

    @Test
    void save_nameBlank_returnsFalse() {
        Staff staff = new Staff();
        staff.setName("");
        staff.setPhone("13800000000");

        boolean result = staffService.save(staff);

        assertFalse(result);
        verifyNoInteractions(staffMapper);
    }

    @Test
    void save_validNewStaffAndMapperSucceeds_returnsTrue() {
        Staff staff = new Staff();
        staff.setId(null);
        staff.setName("张三");
        staff.setPhone("13800000000");
        when(staffMapper.insert(any(Staff.class))).thenReturn(1);

        boolean result = staffService.save(staff);

        assertTrue(result);
        verify(staffMapper).insert(any(Staff.class));
        verify(staffMapper, never()).updateById(any(Staff.class));
    }

    @Test
    void list_returnsListFromMapper() {
        Staff staff1 = new Staff();
        staff1.setId(1);
        staff1.setName("张三");
        Staff staff2 = new Staff();
        staff2.setId(2);
        staff2.setName("李四");
        List<Staff> mockList = List.of(staff1, staff2);
        when(staffMapper.selectList(any(LambdaQueryWrapper.class))).thenReturn(mockList);

        List<Staff> result = staffService.list(null, null, null);

        assertEquals(mockList, result);
        verify(staffMapper).selectList(any(LambdaQueryWrapper.class));
    }
}
