package com.dluxe.manager;

import com.dluxe.manager.application.CreateCustomerUseCaseTest;
import com.dluxe.manager.application.CreateQuoteUseCaseTest;
import com.dluxe.manager.application.GenerateDashboardSummaryUseCaseTest;
import com.dluxe.manager.domain.MoneyTest;

public final class TestRunner {
    private TestRunner() {
    }

    public static void main(String[] args) {
        var tests = new Object[] {
                new MoneyTest(),
                new CreateCustomerUseCaseTest(),
                new CreateQuoteUseCaseTest(),
                new GenerateDashboardSummaryUseCaseTest()
        };

        for (var test : tests) {
            run(test);
        }

        System.out.println("All tests passed");
    }

    private static void run(Object test) {
        try {
            for (var method : test.getClass().getDeclaredMethods()) {
                if (method.getParameterCount() == 0 && method.getName().startsWith("test")) {
                    method.setAccessible(true);
                    method.invoke(test);
                }
            }
        } catch (ReflectiveOperationException exception) {
            throw new RuntimeException("Test failed in " + test.getClass().getSimpleName(), exception);
        }
    }
}
