package com.example.jpabasic.model.entity;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
//@Getter
//@Setter
//@ToString
//@NoArgsConstructor
//@RequiredArgsConstructor //final로 되어있는 것들을 만들어주는 생성자, entity용 아님
//@AllArgsConstructor //모든 프로퍼티
@Data
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    // IDENTITY - SEQUENCE => 결과적인 작동형태가 같음
    // @GeneratedValue(strategy = GenerationType.IDENTITY) - 교안에는 이걸로...(가장 많이 쓰는 타입, auto increment)
    // @GeneratedValue(strategy = GenerationType.SEQUENCE) - 그걸 추적
    // @GeneratedValue(strategy = GenerationType.UUID) - 오늘 최종 실습
    private Long id;
    private String name;
}
