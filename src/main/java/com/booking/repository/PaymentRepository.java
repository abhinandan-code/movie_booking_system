package com.booking.repository;

import com.booking.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: PaymentRepository
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
}
