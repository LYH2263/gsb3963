package com.example.contact.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.contact.entity.Staff;
import com.example.contact.mapper.StaffMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class StaffService {
    @Autowired
    private StaffMapper staffMapper;

    public List<Staff> list(String name, String phone, String address) {
        LambdaQueryWrapper<Staff> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.eq(Staff::getName, name);
        }
        if (StringUtils.hasText(phone)) {
            wrapper.eq(Staff::getPhone, phone);
        }
        if (StringUtils.hasText(address)) {
            wrapper.like(Staff::getAddress, address);
        }
        return staffMapper.selectList(wrapper);
    }

    public boolean save(Staff staff) {
        if (!StringUtils.hasText(staff.getName()) || !StringUtils.hasText(staff.getPhone())) {
            return false;
        }
        if (staff.getId() == null) {
            return staffMapper.insert(staff) > 0;
        } else {
            return staffMapper.updateById(staff) > 0;
        }
    }

    public boolean delete(Integer id) {
        return staffMapper.deleteById(id) > 0;
    }
}
