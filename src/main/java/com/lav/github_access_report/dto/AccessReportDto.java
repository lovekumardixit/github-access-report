package com.lav.github_access_report.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@Schema(description = "Access report mapping users to repository access lists")
public class AccessReportDto {

    @Schema(description = "Mapping from username to list of repository access entries")
    private Map<String, List<RepositoryAccessDto>> userAccess;

}