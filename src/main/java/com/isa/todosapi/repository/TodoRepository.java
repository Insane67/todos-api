package com.isa.todosapi.repository;

import com.isa.todosapi.entity.Todo;
import com.isa.todosapi.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepository extends CrudRepository<Todo, Long> {

    // Method ismini findBy dan sonra entity nin field ismi olan Owner ı yazıyoruz
    List<Todo> findByOwner(User owner);
    // 2 field a göre arama yapmak istersek findBy dan sonra field isimlerini And ile birleştiriyoruz
    // Yani bir todoyu argüman olarak verdiğimiz id ve owner a göre arayacak
    Optional<Todo> findByIdAndOwner(long id, User owner);



}
