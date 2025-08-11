package com.example.demo.service;

import com.example.demo.model.Item;
import com.example.demo.model.Order;
import com.example.demo.model.Task;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Component
public class Service {

    private final Map<Long, Task> tasks = new LinkedHashMap<>();
    private final List<Item> items = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong taskIdGen = new AtomicLong(1);

    @PostConstruct
    public void init() {
        addTask(new Task(null, "示例任务1", "描述1", "todo"));
        addTask(new Task(null, "示例任务2", "描述2", "done"));
        for (int i = 1; i <= 50; i++) {
            items.add(new Item(i, "Item " + i));
        }
        orders.add(new Order(1L, 9.99, "paid"));
        orders.add(new Order(2L, 19.50, "unpaid"));
        orders.add(new Order(3L, 5.00, "paid"));
        orders.add(new Order(4L, 3.50, "refunded"));
    }

    public List<Task> listTasks() {
        return new ArrayList<>(tasks.values());
    }
    public Task addTask(Task t) {
        long id = taskIdGen.getAndIncrement();
        t.setId(id);
        tasks.put(id, t);
        return t;
    }

    public List<Item> getItemsPage(int page, int limit) {
        int from = Math.max(0, (page - 1) * limit);
        int to = Math.min(items.size(), from + limit);
        if (from >= items.size()) return Collections.emptyList();
        return items.subList(from, to);
    }
    public int getItemsTotal() {
        return items.size();
    }

    public List<Item> searchItems(String keyword) {
        String k = keyword == null ? "" : keyword.toLowerCase();
        return items.stream().filter(i -> i.getName().toLowerCase().contains(k)).collect(Collectors.toList());
    }

    public List<Order> listOrders() {
        return orders;
    }
}
