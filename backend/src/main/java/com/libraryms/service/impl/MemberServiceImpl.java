package com.libraryms.service.impl;

import com.libraryms.exception.BusinessRuleException;
import com.libraryms.model.dto.request.MemberRequest;
import com.libraryms.model.dto.response.MemberResponse;
import com.libraryms.model.entity.Member;
import com.libraryms.model.enums.LoanStatus;
import com.libraryms.model.enums.MemberStatus;
import com.libraryms.repository.LoanRepository;
import com.libraryms.repository.MemberRepository;
import com.libraryms.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;

    @Override
    public MemberResponse registerMember(MemberRequest request) {
        // TODO: [F-04] Check for duplicate email:
        //         if (memberRepository.existsByEmail(request.getEmail()))
        //             throw new BusinessRuleException("A member with email '" + request.getEmail() + "' already exists")
        //
        //       Save a new Member first (to get the generated ID):
        //         Member member = Member.builder()
        //             .firstName(request.getFirstName())
        //             .lastName(request.getLastName())
        //             .email(request.getEmail())
        //             .phone(request.getPhone())
        //             .status(MemberStatus.ACTIVE)
        //             .joinedAt(LocalDate.now())
        //             .build();
        //         Member saved = memberRepository.save(member);
        //
        //       Then generate memberNumber from the ID and save again:
        //         saved.setMemberNumber(String.format("MEM-%05d", saved.getId()));
        //         memberRepository.save(saved);
        //
        //       Return toResponse(saved, 0)
        throw new UnsupportedOperationException("F-04 not implemented yet — see features/member-management/feature.md");
    }

    @Override
    public List<MemberResponse> getAllMembers() {
        // TODO: [F-05] Fetch all members from memberRepository.findAll()
        //       For each member, count active loans:
        //         long count = loanRepository.countByMemberIdAndStatus(member.getId(), LoanStatus.ACTIVE)
        //       Map each to MemberResponse using toResponse(member, activeCount)
        //       Return the mapped list
        throw new UnsupportedOperationException("F-05 not implemented yet — see features/member-management/feature.md");
    }

    // ─── Private mapper ────────────────────────────────────────────────────────
    private MemberResponse toResponse(Member member, long activeLoansCount) {
        return MemberResponse.builder()
                .id(member.getId())
                .memberNumber(member.getMemberNumber())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .fullName(member.getFirstName() + " " + member.getLastName())
                .email(member.getEmail())
                .phone(member.getPhone())
                .status(member.getStatus())
                .joinedAt(member.getJoinedAt())
                .activeLoansCount(activeLoansCount)
                .build();
    }
}
