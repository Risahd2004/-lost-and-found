package com.lostandfound.repository;

import com.lostandfound.entity.Item;
import com.lostandfound.entity.Request;
import com.lostandfound.entity.User;
import com.lostandfound.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByRequester(User requester);
    List<Request> findByStatus(RequestStatus status);
    List<Request> findByItem(Item item);
    boolean existsByRequesterAndItem(User requester, Item item);
}
