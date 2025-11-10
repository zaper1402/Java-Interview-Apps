package org.ashir.basicinterviewfeatures.user.dto;

import lombok.Data;
import org.ashir.basicinterviewfeatures.user.dao.User;

@Data
public class UsersRespDto {
    private Long id;
    private String name;

    public UsersRespDto(User user) {
        this.id = user.getId();
        this.name = user.getName();
    }
}
