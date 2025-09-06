package org.personal.project.entities;

import lombok.Data;
import lombok.Getter;


import java.time.LocalDateTime;

@Data
public class User {
    @Getter
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String pass;
    private LocalDateTime createdTimeStamp;
}

