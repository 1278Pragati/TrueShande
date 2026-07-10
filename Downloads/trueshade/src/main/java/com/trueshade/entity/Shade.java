package com.trueshade.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.*;

@Entity
@Table(name = "shades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shade extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "hex_code")
    private String hexCode; // Optional: to show a color block on the frontend UI

    @Column(columnDefinition = "TEXT")
    private String description;

    // Many Shades -> 1 Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // 1 Shade -> Many Reviews
    @Builder.Default
    @OneToMany(mappedBy = "shade", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();
}
