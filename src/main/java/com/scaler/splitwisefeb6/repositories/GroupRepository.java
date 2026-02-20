package com.scaler.splitwisefeb6.repositories;

import com.scaler.splitwisefeb6.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GroupRepository extends JpaRepository<Group, Long>
{
    @Override
    Optional<Group> findById(Long id);
}
