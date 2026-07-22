package com.lav.github_access_report.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@AllArgsConstructor
@Schema(description = "Repository access entry")
public class RepositoryAccessDto {

    @Schema(description = "Repository name", example = "repo-name")
    private String repositoryName;

    @Schema(description = "Permission level", example = "admin")
    private String permission;

}