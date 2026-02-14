package com.talha.aihiring.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "answer_evaluations")
@Getter
@Setter
@NoArgsConstructor
public class AnswerEvaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private InterviewQuestion question;

    @Lob
    private String answer;

    private Double aiScore;

    @Lob
    private String feedback;
}
