package com.tarun.instagram_clone.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "following",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"follower_id", "following_id"})
        })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Following {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long followingid;

    /**
     * The user who is doing the following (e.g., User A follows User B → follower = A)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "follower_id", nullable = false)
    private User follower;

    /**
     * The user being followed (e.g., User A follows User B → following = B)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "following_id", nullable = false)
    private User following;
}
