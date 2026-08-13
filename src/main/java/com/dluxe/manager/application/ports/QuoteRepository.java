package com.dluxe.manager.application.ports;

import com.dluxe.manager.domain.model.Quote;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface QuoteRepository {
    Quote save(Quote quote);

    Optional<Quote> findById(UUID id);

    List<Quote> findAll();
}
