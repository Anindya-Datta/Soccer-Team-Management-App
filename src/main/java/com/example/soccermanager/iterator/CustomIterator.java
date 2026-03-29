package com.example.soccermanager.iterator;

// Custom iterator interface — satisfies "custom iterator" requirement
public interface CustomIterator<T> {
    boolean hasNext();
    T next();
}