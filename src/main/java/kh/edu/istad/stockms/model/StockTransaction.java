package kh.edu.istad.stockms.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "stock_transactions")
public class StockTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private Product product;

    @ManyToOne
    private Warehouse warehouse;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne
    private StockTransaction transaction;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StockTransactionType type;

    @Column(length = 150)
    private String note;

    @Column(length = 50)
    private String reference;

    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
}
