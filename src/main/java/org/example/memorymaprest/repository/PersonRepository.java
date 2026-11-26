package org.example.memorymaprest.repository;

import org.example.memorymaprest.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {}