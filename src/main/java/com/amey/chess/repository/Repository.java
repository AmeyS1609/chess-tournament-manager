package com.amey.chess.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Repository<T>{
    private final Map<Integer,T> storage;

    public Repository(){
        storage = new HashMap<>();
    }

    public void save(int id, T entity){
        if(id<=0||entity==null){
            throw new IllegalArgumentException("Invalid ID or Entity!");
        }
        if(storage.containsKey(id)){
            throw new IllegalArgumentException("ID already exists!");
        }
        storage.put(id,entity);
    }

    public T findById(int id){
        if(id<=0){
            throw new IllegalArgumentException("Invalid ID!");
        }
        if(!(storage.containsKey(id))){
            throw new IllegalArgumentException("ID does not exists!");
        }
        return storage.get(id);
    }

    public List<T> findAll(){
        return  List.copyOf(this.storage.values());
    }

    public void update(int id, T entity){
        if(id<=0||entity==null){
            throw new IllegalArgumentException("Invalid ID or Entity!");
        }
        if(!(storage.containsKey(id))){
            throw new IllegalArgumentException("ID does not exists!");
        }
        storage.put(id,entity);
    }
    public void deleteById(int id){
        if(id<=0){
            throw new IllegalArgumentException("Invalid ID!");
        }
        if(!(storage.containsKey(id))){
            throw new IllegalArgumentException("ID does not exists!");
        }
        this.storage.remove(id);
    }

    public boolean existsById(int id){
        if(id<=0){
            throw new IllegalArgumentException("Invalid ID!");
        }
        return this.storage.containsKey(id);
    }

    public int count(){
        return this.storage.keySet().size();
    }

    public void clear(){
        this.storage.clear();
    }



}