package com.lav.github_access_report.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@Schema(description = "Collaborator information")
public class CollaboratorDto {

    @Schema(description = "Collaborator login", example = "alice")
    private String login;

    @JsonProperty("permissions")
    @Schema(description = "Permission flags for the collaborator")
    private Permission permission;

    @Getter
    @Setter
    @Schema(description = "Permission flags")
    public static class Permission {

        @Schema(description = "Is admin", example = "true")
        private boolean admin;
        @Schema(description = "Has push/write access", example = "true")
        private boolean push;
        @Schema(description = "Has pull/read access", example = "true")
        private boolean pull;

    }
}