package com.example.tuan10.domain.dto.common;

import com.example.tuan10.constant.CommontConstant;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public abstract class DateAuditingDTO {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = CommontConstant.PATTERN_DATE_TIME)
    private LocalDateTime createDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = CommontConstant.PATTERN_DATE_TIME)
    private LocalDateTime lastModifiedDate;
}
