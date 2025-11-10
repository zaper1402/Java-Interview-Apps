package org.ashir.basicinterviewfeatures.user.dto;

import lombok.Data;

@Data
public class UserCreateDto {
    private String name;
    private String userName;
    private Long phone;
}

