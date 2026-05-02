package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;

@RestController
@RequestMapping("/orders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService service;

    @PostMapping("/add")
    public SupplierOrder addOrder(@RequestBody SupplierOrder order) {
        return service.addOrder(order);
    }

    @GetMapping("/all")
    public List<SupplierOrder> getAllOrders() {
        return service.getAllOrders();
    }
}