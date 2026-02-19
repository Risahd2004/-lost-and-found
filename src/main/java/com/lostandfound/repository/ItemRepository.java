package com.lostandfound.repository;

import com.lostandfound.entity.Item;
import com.lostandfound.entity.User;
import com.lostandfound.enums.ItemStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByStatus(ItemStatus status);
    List<Item> findByReportedBy(User user);
    List<Item> findByNameContainingIgnoreCase(String keyword);
}
