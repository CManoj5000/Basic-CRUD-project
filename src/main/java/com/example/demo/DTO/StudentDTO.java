package com.example.demo.DTO;
//We use this to hide the response info to the clients 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor 
@NoArgsConstructor
public class StudentDTO {
    private Integer id;
    private String name;
    private String branch;
    private String phone_no;
    private String email;
}

    