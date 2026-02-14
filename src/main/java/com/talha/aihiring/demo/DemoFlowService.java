package com.talha.aihiring.demo;

import com.talha.aihiring.dto.interview.AnswerDto;
import com.talha.aihiring.dto.interview.CompleteInterviewRequest;
import com.talha.aihiring.dto.interview.FinalHiringResponse;
import com.talha.aihiring.dto.interview.InterviewResponse;
import com.talha.aihiring.entity.InterviewQuestion;
import com.talha.aihiring.repository.InterviewQuestionRepository;
import com.talha.aihiring.service.HiringOutcomeService;
import com.talha.aihiring.service.InterviewCompletionService;
import com.talha.aihiring.service.InterviewService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DemoFlowService {

    private final InterviewService interviewService;
    private final InterviewQuestionRepository questionRepository;
    private final InterviewCompletionService completionService;
    private final HiringOutcomeService hiringOutcomeService;
    private final AiDemoAnswerGenerator demoAnswerGenerator;

    @Transactional
    public DemoFlowResponse run(DemoFlowRequest request) {

        // 1️⃣ Generate Interview
        InterviewResponse interviewResponse =
                interviewService.generate(
                        request.resumeId(),
                        request.jobRoleId(),
                        request.userId()
                );

        UUID interviewId = interviewResponse.interviewId();

        // 2️⃣ Fetch Questions
        List<InterviewQuestion> questions =
                questionRepository.findByInterviewId(interviewId);

        // 3️⃣ Auto-generate Answers
        List<AnswerDto> answers = new ArrayList<>();

        for (InterviewQuestion q : questions) {
            answers.add(
                    new AnswerDto(
                            q.getId(),
                            demoAnswerGenerator.generateAnswer(q.getQuestionText(), q.getDifficulty())
                    )
            );
        }

        // 4️⃣ Complete Interview
        completionService.complete(
                interviewId,
                new CompleteInterviewRequest(answers)
        );

        // 5️⃣ Final Decision + Optional Enhancements
        FinalHiringResponse finalResponse =
                hiringOutcomeService.finalizeHiring(interviewId);

        return new DemoFlowResponse(
                interviewId,
                finalResponse.decision(),
                finalResponse.confidence(),
                finalResponse.overallScore(),
                finalResponse.recruiterSummary(),
                finalResponse.improvementPlan()
        );
    }
}
