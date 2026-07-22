package com.lav.github_access_report.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.Value;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@Schema(description = "Repository")
public class RepositoryDto {

    @Schema(description = "Repository name", example = "repo-name")
    private String name;

    @Schema(description = "Full repository name", example = "owner/repo")
    private String full_name;

}