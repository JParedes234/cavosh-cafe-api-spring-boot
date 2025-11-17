package com.cavosh.cavoshapi.repository;

import com.cavosh.cavoshapi.entity.shared.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, String> {
}
