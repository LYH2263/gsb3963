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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * StaffService 单元测试：使用 JUnit 5 + Mockito Mock StaffMapper，
 * 不依赖 Spring 上下文，也不连接真实 MySQL。
 */
@ExtendWith(MockitoExtension.class)
class StaffServiceTest {

    @Mock
    private StaffMapper staffMapper;

    @InjectMocks
    private StaffService staffService;

    /** 用例①：save 姓名为空时返回 false，且不应触碰 mapper。 */
    @Test
    void save_shouldReturnFalse_whenNameIsBlank() {
        Staff staff = new Staff();
        staff.setName("");
        staff.setPhone("13800000000");

        boolean result = staffService.save(staff);

        assertFalse(result, "姓名为空时 save 应返回 false");
        verify(staffMapper, never()).insert(any());
        verify(staffMapper, never()).updateById(any());
    }

    /** 用例②：save 传入合法联系人（id 为 null）且 mapper.insert 返回成功时返回 true。 */
    @Test
    void save_shouldReturnTrue_whenValidStaffAndInsertSucceeds() {
        Staff staff = new Staff();
        staff.setName("张三");
        staff.setPhone("13800000000");
        // id 为 null，走 insert 分支

        when(staffMapper.insert(staff)).thenReturn(1);

        boolean result = staffService.save(staff);

        assertTrue(result, "合法联系人且 insert 成功时 save 应返回 true");
        verify(staffMapper).insert(staff);
        verify(staffMapper, never()).updateById(any());
    }

    /** 用例③：list 调用后返回 mapper 给出的列表。 */
    @Test
    void list_shouldReturnListFromMapper() {
        Staff staff1 = new Staff();
        staff1.setName("张三");
        Staff staff2 = new Staff();
        staff2.setName("李四");
        List<Staff> expected = Arrays.asList(staff1, staff2);

        when(staffMapper.selectList(any())).thenReturn(expected);

        List<Staff> actual = staffService.list(null, null, null);

        assertSame(expected, actual, "list 应原样返回 mapper 给出的列表");
        assertEquals(2, actual.size());
        verify(staffMapper).selectList(any());
    }
}
