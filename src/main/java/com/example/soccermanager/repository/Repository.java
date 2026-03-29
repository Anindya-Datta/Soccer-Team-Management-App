package com.example.soccermanager.repository;

import com.example.soccermanager.model.SoccerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Generic Repository — satisfies "Generic Data Repository" requirement
// T must extend SoccerEntity (bounded type parameter)
public class Repository<T extends SoccerEntity> {

    private final List<T> items = new ArrayList<>();

    /** Returns a copy of all stored items */
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    /** Adds an item; throws if null */
    public void add(T item) {
        if (item == null) throw new IllegalArgumentException("Cannot add null item to repository");
        items.add(item);
    }

    /**
     * Filters items using a Predicate lambda — generic filter method.
     * Lambda usage #1: callers pass lambdas like  team -> team.getLeague().equals("La Liga")
     */
    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) throw new IllegalArgumentException("Predicate cannot be null");
        return items.stream()
                .filter(predicate)          // lambda used here
                .collect(Collectors.toList());
    }

    public int size() { return items.size(); }
}