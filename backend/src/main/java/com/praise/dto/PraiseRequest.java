package com.praise.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PraiseRequest {

    @NotBlank(message = "보내는 사람은 필수입니다")
    @Size(max = 50, message = "이름은 50자 이내여야 합니다")
    private String sender;

    @NotBlank(message = "받는 사람은 필수입니다")
    @Size(max = 50, message = "이름은 50자 이내여야 합니다")
    private String receiver;

    @NotBlank(message = "칭찬 메시지는 필수입니다")
    @Size(max = 500, message = "메시지는 500자 이내여야 합니다")
    private String message;
}
