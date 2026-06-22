package com.libraryms.controller;

import com.libraryms.model.dto.request.MemberRequest;
import com.libraryms.model.dto.response.MemberResponse;
import com.libraryms.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
@Tag(name = "Members", description = "Manage library members")
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    @Operation(summary = "List all members", description = "Returns all registered members with their active loan count.")
    @ApiResponse(responseCode = "200", description = "Members retrieved")
    public ResponseEntity<List<MemberResponse>> getAllMembers() {
        // TODO: [F-05] return ResponseEntity.ok(memberService.getAllMembers());
        return ResponseEntity.ok(List.of());
    }

    @PostMapping
    @Operation(summary = "Register a member", description = "Creates a new member account. Generates a memberNumber. Rejects duplicate email.")
    @ApiResponse(responseCode = "201", description = "Member registered")
    @ApiResponse(responseCode = "400", description = "Validation error")
    @ApiResponse(responseCode = "409", description = "Email already in use")
    public ResponseEntity<MemberResponse> registerMember(@Valid @RequestBody MemberRequest request) {
        // TODO: [F-04] return ResponseEntity.status(HttpStatus.CREATED).body(memberService.registerMember(request));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
