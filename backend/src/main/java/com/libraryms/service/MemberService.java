package com.libraryms.service;

import com.libraryms.model.dto.request.MemberRequest;
import com.libraryms.model.dto.response.MemberResponse;

import java.util.List;

public interface MemberService {

    /** F-04: Register a new member; generate memberNumber; reject duplicate email */
    MemberResponse registerMember(MemberRequest request);

    /** F-05: Return all members with their active loan count */
    List<MemberResponse> getAllMembers();
}
