package com.harsh.user.service.UserService.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "micro_users")
public class User {

    @Id
    @Column(name = "user_id")
    private String userId;

    @Column(name = "name", length = 20)
    private String name;

    @Column(name = "email")
//    @JsonProperty("Email")
    private String Email;

    @Column(name = "about")
//    @JsonProperty("About")
    private String About;

    @Transient
    private List<Rating> ratings = new ArrayList<>();
}
