package com.mukul.hospitalmanagement.dto;

import com.mukul.hospitalmanagement.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // for getters, setters, toString etc
@AllArgsConstructor
@NoArgsConstructor

// this is type
public class BloodGroupCountResponseEntity {
    private BloodGroupType bloodGroupType;
    private Long count;
}
