package com.gdg.dto;

import java.util.UUID;

public class SubmitCodeRequest {
    public UUID roomId;
    public UUID problemId;
    public UUID userId;
    public String language;
    public String code;
}
