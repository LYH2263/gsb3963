package com.example.contact.controller;

import com.example.contact.common.Result;
import com.example.contact.entity.Staff;
import com.example.contact.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {
    @Autowired
    private StaffService staffService;

    @GetMapping("/list")
    public Result<List<Staff>> list(@RequestParam(required = false) String name,
                                   @RequestParam(required = false) String phone,
                                   @RequestParam(required = false) String address) {
        return Result.success(staffService.list(name, phone, address));
    }

    @PostMapping("/save")
    public Result<Void> save(@RequestBody Staff staff) {
        if (staffService.save(staff)) {
            return Result.success();
        }
        return Result.error("保存失败");
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        if (staffService.delete(id)) {
            return Result.success();
        }
        return Result.error("删除失败");
    }
}
