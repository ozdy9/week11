package com.example.week11.repository;

import com.example.week11.model.SoccerEntity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Repository<T extends SoccerEntity> implements Iterable<T> {

    private final List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }


    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }


    public boolean remove(T item) {
        if (item == null) {
            return false;
        }
        return items.remove(item);
    }


    public T getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }


    public List<T> getAll() {
        return new ArrayList<>(items);
    }


    public int size() {
        return items.size();
    }

    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            return new ArrayList<>();
        }

        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }


    public void processItems(Consumer<T> processor) {
        if (processor != null) {
            items.forEach(processor);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return items.iterator();
    }
}
