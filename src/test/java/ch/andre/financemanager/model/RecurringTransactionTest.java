package ch.andre.financemanager.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Currency;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

import static org.junit.jupiter.api.Assertions.*;

class RecurringTransactionTest {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account(
                "Privatkonto",
                AccountType.CHECKING,
                new BigDecimal("2500.00"),
                Currency.getInstance("CHF")
        );
    }

    private RecurringTransaction createRecurringTransaction() {
        return new RecurringTransaction(
                account,
                new BigDecimal("5000.00"),
                "Monatslohn",
                TransactionType.INCOME,
                Category.SALARY,
                RecurrenceFrequency.MONTHLY,
                WeekendRule.PREVIOUS_FRIDAY,
                LocalDate.of(2027, 1, 25),
                null
        );
    }

    @Test
    void shouldCreateRecurringTransaction() {
        LocalDate startDate = LocalDate.of(2027, 1, 25);

        RecurringTransaction recurringTransaction =
                new RecurringTransaction(
                        account,
                        new BigDecimal("5000.00"),
                        "Monatslohn",
                        TransactionType.INCOME,
                        Category.SALARY,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.PREVIOUS_FRIDAY,
                        startDate,
                        null
                );

        assertNotNull(recurringTransaction.getId());
        assertSame(account, recurringTransaction.getAccount());
        assertEquals(new BigDecimal("5000.00"), recurringTransaction.getAmount());
        assertEquals("Monatslohn", recurringTransaction.getDescription());
        assertEquals(TransactionType.INCOME, recurringTransaction.getType());
        assertEquals(Category.SALARY, recurringTransaction.getCategory());
        assertEquals(RecurrenceFrequency.MONTHLY, recurringTransaction.getFrequency());
        assertEquals(WeekendRule.PREVIOUS_FRIDAY, recurringTransaction.getWeekendRule());
        assertEquals(startDate, recurringTransaction.getStartDate());
        assertNull(recurringTransaction.getEndDate());
        assertEquals(startDate, recurringTransaction.getNextExecutionDate());
        assertTrue(recurringTransaction.isActive());
    }

    @Test
    void shouldRestoreRecurringTransaction() {
        UUID id = UUID.randomUUID();

        LocalDate startDate = LocalDate.of(2027, 1, 25);
        LocalDate endDate = LocalDate.of(2027, 12, 31);
        LocalDate nextExecutionDate = LocalDate.of(2027, 4, 25);

        RecurringTransaction recurringTransaction =
                new RecurringTransaction(
                        id,
                        account,
                        new BigDecimal("5000.00"),
                        "Monatslohn",
                        TransactionType.INCOME,
                        Category.SALARY,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.PREVIOUS_FRIDAY,
                        startDate,
                        endDate,
                        nextExecutionDate,
                        false
                );

        assertEquals(id, recurringTransaction.getId());
        assertSame(account, recurringTransaction.getAccount());
        assertEquals(startDate, recurringTransaction.getStartDate());
        assertEquals(endDate, recurringTransaction.getEndDate());
        assertEquals(nextExecutionDate, recurringTransaction.getNextExecutionDate());
        assertFalse(recurringTransaction.isActive());
    }

    @Test
    void shouldGenerateUniqueIds() {
        LocalDate startDate = LocalDate.of(2027, 1, 25);

        RecurringTransaction first = new RecurringTransaction(
                account,
                new BigDecimal("5000.00"),
                "Monatslohn",
                TransactionType.INCOME,
                Category.SALARY,
                RecurrenceFrequency.MONTHLY,
                WeekendRule.PREVIOUS_FRIDAY,
                startDate,
                null
        );

        RecurringTransaction second = new RecurringTransaction(
                account,
                new BigDecimal("5000.00"),
                "Monatslohn",
                TransactionType.INCOME,
                Category.SALARY,
                RecurrenceFrequency.MONTHLY,
                WeekendRule.PREVIOUS_FRIDAY,
                startDate,
                null
        );

        assertNotNull(first.getId());
        assertNotNull(second.getId());
        assertNotEquals(first.getId(), second.getId());
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new RecurringTransaction(
                        account,
                        new BigDecimal("-450.00"),
                        "Leasingrate",
                        TransactionType.EXPENSE,
                        Category.GROCERIES,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.EXACT_DATE,
                        LocalDate.of(2027, 1, 25),
                        null
                )
        );
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new RecurringTransaction(
                        account,
                        BigDecimal.ZERO,
                        "Leasingrate",
                        TransactionType.EXPENSE,
                        Category.GROCERIES,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.EXACT_DATE,
                        LocalDate.of(2027, 1, 25),
                        null
                )
        );
    }

    @Test
    void shouldRejectNullAmount() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setAmount(null)
        );
    }

    @Test
    void shouldRejectNullType() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setType(null)
        );
    }

    @Test
    void shouldRejectNullCategory() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setCategory(null)
        );
    }

    @Test
    void shouldRejectNullFrequency() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setFrequency(null)
        );
    }

    @Test
    void shouldRejectNullWeekendRule() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setWeekendRule(null)
        );
    }

    @Test
    void shouldRejectNullId() {
        assertThrows(
                NullPointerException.class,
                () -> new RecurringTransaction(
                        null,
                        account,
                        new BigDecimal("5000.00"),
                        "Monatslohn",
                        TransactionType.INCOME,
                        Category.SALARY,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.PREVIOUS_FRIDAY,
                        LocalDate.of(2027, 1, 25),
                        null,
                        LocalDate.of(2027, 1, 25),
                        true
                )
        );
    }

    @Test
    void shouldRejectNullAccount() {
        assertThrows(
                NullPointerException.class,
                () -> new RecurringTransaction(
                        null,
                        new BigDecimal("5000.00"),
                        "Monatslohn",
                        TransactionType.INCOME,
                        Category.SALARY,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.PREVIOUS_FRIDAY,
                        LocalDate.of(2027, 1, 25),
                        null
                )
        );
    }

    @Test
    void shouldRejectNullStartDate() {
        assertThrows(
                NullPointerException.class,
                () -> new RecurringTransaction(
                        account,
                        new BigDecimal("5000.00"),
                        "Monatslohn",
                        TransactionType.INCOME,
                        Category.SALARY,
                        RecurrenceFrequency.MONTHLY,
                        WeekendRule.PREVIOUS_FRIDAY,
                        null,
                        null
                )
        );

    }

    @Test
    void shouldRejectNullDescription() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                IllegalArgumentException.class,
                () -> recurringTransaction.setDescription(null)
        );
    }


    @Test
    void shouldRejectEmptyDescription() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                IllegalArgumentException.class,
                () -> recurringTransaction.setDescription("")
        );
    }

    @Test
    void shouldRejectBlankDescription() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                IllegalArgumentException.class,
                () -> recurringTransaction.setDescription("    ")
        );
    }

    @Test
    void shouldTrimDescription() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        recurringTransaction.setDescription("   Monatslohn    ");

        assertEquals(
                "Monatslohn",
                recurringTransaction.getDescription()
        );
    }

    @Test
    void shouldRejectEndDateBeforeStartDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                IllegalArgumentException.class,
                ()-> recurringTransaction.setEndDate(
                        LocalDate.of(2027,1,24)
                )
        );
    }

    @Test
    void shouldAllowEndDateEqualToStartDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        recurringTransaction.setEndDate(
                recurringTransaction.getStartDate()
        );

        assertEquals(
                recurringTransaction.getStartDate(),
                recurringTransaction.getEndDate()
        );
    }

    @Test
    void shouldAllowRemovingEndDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        recurringTransaction.setEndDate(
                LocalDate.of(2027,12,31)
        );

        recurringTransaction.setEndDate(null);

        assertNull(recurringTransaction.getEndDate());
    }

    @Test
    void shouldRejectNullNextExecutionDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                NullPointerException.class,
                () -> recurringTransaction.setNextExecutionDate(null)
        );
    }

    @Test
    void shouldRejectNextExecutionDateBeforStartDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertThrows(
                IllegalArgumentException.class,
                () -> recurringTransaction.setNextExecutionDate(
                        LocalDate.of(2027,1,24)
                )
        );
    }

    @Test
    void shouldAllowNextExecutionDateAfterEndDate() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        recurringTransaction.setEndDate(
                LocalDate.of(2027, 3, 31)
        );

        recurringTransaction.setNextExecutionDate(
                LocalDate.of(2027, 4, 25)
        );

        assertEquals(
                LocalDate.of(2027, 4, 25),
                recurringTransaction.getNextExecutionDate()
        );
    }

    @Test
    void shouldDeactivateRecurringTransaction() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        assertTrue(recurringTransaction.isActive());

        recurringTransaction.setActive(false);

        assertFalse(recurringTransaction.isActive());
    }

    @Test
    void shouldReactivateRecurringTransaction() {
        RecurringTransaction recurringTransaction =
                createRecurringTransaction();

        recurringTransaction.setActive(false);

        assertFalse(recurringTransaction.isActive());

        recurringTransaction.setActive(true);

        assertTrue(recurringTransaction.isActive());
    }


}


