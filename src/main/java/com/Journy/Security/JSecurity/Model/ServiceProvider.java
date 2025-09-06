package com.Journy.Security.JSecurity.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.Journy.Security.JSecurity.Constant.HelpType;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServiceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Long mobileNo;
    private String password;
    private double latitude;
    private double longitude;
    private String landMark;

    @Enumerated(EnumType.STRING)
    private HelpType providerType; // FUEL, REPAIR, etc.

    private boolean available;
    // ...contact info, etc.

}
