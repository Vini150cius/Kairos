package com.vinicius_porto.kairos.person;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository já entrega os métodos básicos de CRUD prontos
public interface PersonRepository extends JpaRepository<Person, Long> {
}
