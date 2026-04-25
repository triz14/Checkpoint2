package br.com.fiap3esr.checkpoint2.repository;

import br.com.fiap3esr.checkpoint2.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel, Long> {
}
