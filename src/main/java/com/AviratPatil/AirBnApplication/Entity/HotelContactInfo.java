package com.AviratPatil.AirBnApplication.Entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class HotelContactInfo {

    private String address;
    private String phoneNumber;
    private String email;
    private String location;

}
