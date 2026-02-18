package com.example.retailorder.service;

import com.example.retailorder.dto.*;
import com.example.retailorder.model.*;
import com.example.retailorder.repository.*;
import com.example.retailorder.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.math.BigDecimal;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public ReportService(OrderRepository orderRepository,
                         CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    public SalesReportDto getSalesReport(LocalDate from, LocalDate to) {

        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end = to.atTime(23, 59, 59);

        List<Order> orders = orderRepository.findByOrderDateBetween(start, end);

        SalesReportDto report = new SalesReportDto();
        report.setFromDate(from.toString());
        report.setToDate(to.toString());

        int totalOrders = orders.size();
        int totalItems = 0;
        BigDecimal revenue = BigDecimal.ZERO;

        for (Order order : orders) {
            revenue = revenue.add(order.getTotalAmount());
            for (OrderItem item : order.getOrderItems()) {
                totalItems += item.getQuantity();
            }
        }

        report.setTotalOrders(totalOrders);
        report.setTotalItemsSold(totalItems);
        report.setTotalRevenue(revenue.doubleValue());

        double avg = totalOrders == 0 ? 0 :
                revenue.doubleValue() / totalOrders;

        report.setAverageOrderValue(avg);

        return report;
    }

    public CustomerPurchaseDto getCustomerPurchaseHistory(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<Order> orders = customer.getOrders();

        CustomerPurchaseDto dto = new CustomerPurchaseDto();
        dto.setCustomerId(customerId);
        dto.setCustomerName(customer.getFirstName() + " " + customer.getLastName());
        dto.setTotalOrders(orders.size());

        double totalSpent = orders.stream()
                .map(Order::getTotalAmount)
                .mapToDouble(BigDecimal::doubleValue)
                .sum();

        dto.setTotalSpent(totalSpent);

        List<String> orderNumbers = orders.stream()
                .map(Order::getOrderNumber)
                .collect(Collectors.toList());

        dto.setOrderNumbers(orderNumbers);

        return dto;
    }
}
