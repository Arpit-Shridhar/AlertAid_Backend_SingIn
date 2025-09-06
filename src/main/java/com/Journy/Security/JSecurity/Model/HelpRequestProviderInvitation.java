package com.Journy.Security.JSecurity.Model;


import com.Journy.Security.JSecurity.Constant.HelpRequestStatus;
import com.Journy.Security.JSecurity.Constant.HelpType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "help_request_provider_invitation") //
public class HelpRequestProviderInvitation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long providerId;
    private String name;
    private Long mobileNo;
    private HelpType providerType;
    private String problem;
    private double latitude;
    private double longitude;
    private HelpRequestStatus status;
    private LocalDateTime invitedAt;

}
