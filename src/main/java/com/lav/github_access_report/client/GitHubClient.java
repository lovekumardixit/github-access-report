package com.lav.github_access_report.client;

import com.lav.github_access_report.dto.CollaboratorDto;
import com.lav.github_access_report.dto.RepositoryDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class GitHubClient {

    private final WebClient webClient;

    public GitHubClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<RepositoryDto> getRepositories(String organization) {

        return webClient.get()
                .uri("/orgs/{org}/repos", organization)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        response -> response.createException()
                )
                .bodyToMono(new ParameterizedTypeReference<List<RepositoryDto>>() {})
                .block();

    }

    public List<CollaboratorDto> getCollaborators(String owner, String repository) {

        return webClient.get()
                .uri("/repos/{owner}/{repo}/collaborators", owner, repository)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        response -> response.createException()
                )
                .bodyToMono(new ParameterizedTypeReference<List<CollaboratorDto>>() {})
                .block();

    }

}