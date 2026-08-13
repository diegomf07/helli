package com.dluxe.manager.infrastructure.memory;

import com.dluxe.manager.application.ports.QuoteRepository;
import com.dluxe.manager.domain.model.Quote;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class InMemoryQuoteRepository implements QuoteRepository {
    private final LinkedHashMap<UUID, Quote> store = new LinkedHashMap<>();

    @Override
    public synchronized Quote save(Quote quote) {
        store.put(quote.id(), quote);
        return quote;
    }

    @Override
    public synchronized Optional<Quote> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public synchronized List<Quote> findAll() {
        return new ArrayList<>(store.values());
    }
}
