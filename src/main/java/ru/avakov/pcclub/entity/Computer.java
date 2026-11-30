package ru.avakov.pcclub.entity;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;

@Entity // класс помечен как сущность БД
// Hibernate ищет таблицу по имени класса
@Table(name = "computers") // явно указывается нужная таблица
public class Computer {

    public Computer() {

    }

    public Computer(String number, Zone zone, BigDecimal hourlyPrice) {
        this.number = number;
        this.zone = zone;
        status = ComputerStatus.AVAILABLE;
        this.hourlyPrice = hourlyPrice;
        createdAt = Instant.now();
    }

    @Id // первичный ключ
    @GeneratedValue(strategy = GenerationType.IDENTITY) // значение генерирует БД
    private Long id;

    @Column(name = "number", nullable = false, unique = true, length = 20)
    private String number;

    @Enumerated(EnumType.STRING) // использовать строковое представление enum вместо индекса
    @Column(name = "zone", nullable = false, length = 20) // ссылка на столбец
    private Zone zone; // столбец zone связывается с полем типа Zone

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ComputerStatus status;

    @Column(name = "hourly_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal hourlyPrice;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    // Значения управляются через рефлексию, нужны ли методы доступа?
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Zone getZone() {
        return zone;
    }

    public void setZone(Zone zone) {
        this.zone = zone;
    }

    public ComputerStatus getStatus() {
        return status;
    }

    public void setStatus(ComputerStatus status) {
        this.status = status;
    }

    public BigDecimal getHourlyPrice() {
        return hourlyPrice;
    }

    public void setHourlyPrice(BigDecimal hourlyPrice) {
        this.hourlyPrice = hourlyPrice;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
