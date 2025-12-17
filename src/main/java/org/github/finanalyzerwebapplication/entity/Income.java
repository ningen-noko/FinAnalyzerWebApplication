package org.github.finanalyzerwebapplication.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "income")
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "source", nullable = false)
    private SourcesOfIncome source;

    @Column(name = "sum", nullable = false)
    private double sum;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "frequency", nullable = false)
    private FrequencyOfIncome frequency;

    @Column(name = "description", nullable = false, length = 150)
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Income() { }

    public Income(SourcesOfIncome source,
                  double sum,
                  LocalDate date,
                  FrequencyOfIncome frequency,
                  String description,
                  User user) {
        this.source = source;
        this.sum = sum;
        this.date = date;
        this.frequency = frequency;
        this.description = description;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public SourcesOfIncome getSource() {
        return source;
    }

    public void setSource(SourcesOfIncome source) {
        this.source = source;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public FrequencyOfIncome getFrequency() {
        return frequency;
    }

    public void setFrequency(FrequencyOfIncome frequency) {
        this.frequency = frequency;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
