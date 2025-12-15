package com.example.productapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.productapi.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
