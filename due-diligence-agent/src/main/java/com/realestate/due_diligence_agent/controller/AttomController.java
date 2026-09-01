package com.realestate.due_diligence_agent.controller;

import com.realestate.due_diligence_agent.service.AttomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/attom")
@RequiredArgsConstructor
public class AttomController {

    private final AttomService attomService;

    @GetMapping("/basicprofile")
    public String getBasicProfile(@RequestParam String address) {
        return attomService.getBasicProfile(address);
    }
}