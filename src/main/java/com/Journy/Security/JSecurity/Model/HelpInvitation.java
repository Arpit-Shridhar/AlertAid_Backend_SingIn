package com.Journy.Security.JSecurity.Model;

import com.Journy.Security.JSecurity.Constant.HelpType;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class HelpInvitation {


    private class User{
        private Long id;
        private String name;
        private  String eamilId;
        private Long mobileNo;
        private String landMark;
    }
    private HelpType providerType;
    private String problem;
    private double latitude;
    private double longitude;

    @Override
    public String toString() {
        return "HelpInvitation{" +
                "providerType=" + providerType +
                ", problem='" + problem + '\'' +
                '}';
    }
}
