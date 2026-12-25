package ch.andre.financemanager.model;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class RecurringTransaction {

    private final UUID id;
    private final Account account;

    private BigDecimal amount;
    private String description;
    private TransactionType type;
    private Category category;

    private RecurrenceFrequency frequency;
    private WeekendRule weekendRule;

    private final LocalDate startDate;
    private LocalDate endDate;
    private LocalDate nextExecutionDate;

    private boolean active;

    public RecurringTransaction(
            UUID id,
            Account account,
            BigDecimal amount,
            String description,
            TransactionType type,
            Category category,
            RecurrenceFrequency frequency,
            WeekendRule weekendRule,
            LocalDate startDate,
            LocalDate endDate,
            LocalDate nextExecutionDate,
            boolean active
    ) {
        this.id = Objects.requireNonNull(
                id,
                "Die ID darf nicht null sein."
        );

        this.account = Objects.requireNonNull(
                account,
                "Das Konto darf nicht null sein."
        );

        this.startDate = Objects.requireNonNull(
                startDate,
                "Das Startdatum darf nicht null sein."
        );

        setAmount(amount);
        setDescription(description);
        setType(type);
        setCategory(category);
        setFrequency(frequency);
        setWeekendRule(weekendRule);
        setEndDate(endDate);
        setNextExecutionDate(nextExecutionDate);
        setActive(active);
    }

    public RecurringTransaction(
            Account account,
            BigDecimal amount,
            String description,
            TransactionType type,
            Category category,
            RecurrenceFrequency frequency,
            WeekendRule weekendRule,
            LocalDate startDate,
            LocalDate endDate
    ) {
        this(
                UUID.randomUUID(),
                account,
                amount,
                description,
                type,
                category,
                frequency,
                weekendRule,
                startDate,
                endDate,
                startDate,
                true
        );
    }

    public UUID getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        Objects.requireNonNull(
                amount,
                "Der Betrag darf nicht null sein."
        );

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Der Betrag muss grösser als null sein."
            );
        }

        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Die Beschreibung darf nicht leer sein."
            );
        }

        this.description = description.trim();
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = Objects.requireNonNull(
                type,
                "Die Buchungsart darf nicht null sein."
        );
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = Objects.requireNonNull(
                category,
                "Die Kategorie darf nicht null sein."
        );
    }

    public RecurrenceFrequency getFrequency() {
        return frequency;
    }

    public void setFrequency(RecurrenceFrequency frequency) {
        this.frequency = Objects.requireNonNull(
                frequency,
                "Das Wiederholungsintervall darf nicht null sein."
        );
    }

    public WeekendRule getWeekendRule() {
        return weekendRule;
    }

    public void setWeekendRule(WeekendRule weekendRule) {
        this.weekendRule = Objects.requireNonNull(
                weekendRule,
                "Die Wochenendregel darf nicht null sein."
        );
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Das Enddatum darf nicht vor dem Startdatum liegen."
            );
        }

        this.endDate = endDate;
    }

    public LocalDate getNextExecutionDate() {
        return nextExecutionDate;
    }

    public void setNextExecutionDate(LocalDate nextExecutionDate) {
        Objects.requireNonNull(
                nextExecutionDate,
                "Der nächste Buchungstermin darf nicht null sein."
        );

        if (nextExecutionDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "Der nächste Buchungstermin darf nicht vor dem Startdatum liegen."
            );
        }

        this.nextExecutionDate = nextExecutionDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
