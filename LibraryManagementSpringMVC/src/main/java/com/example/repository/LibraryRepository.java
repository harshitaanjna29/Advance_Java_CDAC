package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Library;

public interface LibraryRepository extends JpaRepository<Library,Integer> {
}
