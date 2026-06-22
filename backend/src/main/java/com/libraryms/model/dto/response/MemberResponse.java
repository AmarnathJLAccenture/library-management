package com.libraryms.model.dto.response;

import com.libraryms.model.enums.MemberStatus;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberResponse {
    private Long id;
    private String memberNumber;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phone;
    private MemberStatus status;
    private LocalDate joinedAt;
    private long activeLoansCount;
}
