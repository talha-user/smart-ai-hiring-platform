package com.talha.aihiring.controller;

import com.talha.aihiring.demo.DemoFlowRequest;
import com.talha.aihiring.demo.DemoFlowResponse;
import com.talha.aihiring.demo.DemoFlowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hiring")
@RequiredArgsConstructor
public class DemoFlowController {
    private final DemoFlowService demoFlowService;

    @PostMapping("/demo-flow")
    public ResponseEntity<DemoFlowResponse> runDemo(@RequestBody DemoFlowRequest request){
        return ResponseEntity.ok(demoFlowService.run(request));
    }
}
