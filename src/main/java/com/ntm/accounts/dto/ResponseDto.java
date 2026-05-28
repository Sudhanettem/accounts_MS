package com.ntm.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(
        name = "Response",
        description = "Schema to hold Response details"
)
@Data
@AllArgsConstructor
public class ResponseDto {

    @Schema(description = "Response status code details")
    private String statusCode;

    @Schema(description = "Response status message details")
    private String statusMsg;
}
