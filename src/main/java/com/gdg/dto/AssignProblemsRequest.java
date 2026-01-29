package com.gdg.dto;

import java.util.List;
import java.util.UUID;

public class AssignProblemsRequest {
    public UUID roomId;
    public List<UUID> problemIds;
}
