package com.dluxe.manager.application;

import com.dluxe.manager.application.dto.CreateCustomerRequest;
import com.dluxe.manager.application.usecase.CreateCustomerUseCase;
import com.dluxe.manager.infrastructure.memory.InMemoryCustomerRepository;
import java.util.Set;
import static com.dluxe.manager.TestSupport.assertEquals;

public class CreateCustomerUseCaseTest {
    public void testCreatesCustomer() {
        var repository = new InMemoryCustomerRepository();
        var useCase = new CreateCustomerUseCase(repository);

        var customer = useCase.execute(new CreateCustomerRequest(
                "Alex Lopez",
                "+523312345678",
                "alex@example.com",
                Set.of("VIP")
        ));

        assertEquals(1, repository.findAll().size());
        assertEquals("Alex Lopez", customer.name());
    }
}
