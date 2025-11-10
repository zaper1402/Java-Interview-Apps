package org.ashir.basicinterviewfeatures.user.dao;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user_details")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator( name = "user_seq", sequenceName = "user_seq", allocationSize = 50, initialValue = 1)
    private long id;

    @Column(unique = true)
    private String name;
    private String userName;
    private Long phone;



}
