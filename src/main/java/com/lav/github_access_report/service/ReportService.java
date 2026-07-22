package com.lav.github_access_report.service;

import com.lav.github_access_report.client.GitHubClient;
import com.lav.github_access_report.dto.AccessReportDto;
import com.lav.github_access_report.dto.CollaboratorDto;
import com.lav.github_access_report.dto.RepositoryAccessDto;
import com.lav.github_access_report.dto.RepositoryDto;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class ReportService {

    private final GitHubClient gitHubClient;

    private final ExecutorService executorService =
            Executors.newFixedThreadPool(10);

    public ReportService(GitHubClient gitHubClient) {
        this.gitHubClient = gitHubClient;
    }

    public AccessReportDto generateReport(String organization) {

        List<RepositoryDto> repositories =
                gitHubClient.getRepositories(organization);

        Map<String, List<RepositoryAccessDto>> accessMap =
                new HashMap<>();

        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (RepositoryDto repository : repositories) {

            CompletableFuture<Void> future =
                    CompletableFuture.runAsync(() -> {

                        List<CollaboratorDto> collaborators =
                                gitHubClient.getCollaborators(
                                        organization,
                                        repository.getName()
                                );

                        synchronized (accessMap) {

                            for (CollaboratorDto collaborator : collaborators) {

                                String permission =
                                        getPermission(collaborator);

                                accessMap
                                        .computeIfAbsent(
                                                collaborator.getLogin(),
                                                key -> new ArrayList<>()
                                        )
                                        .add(
                                                new RepositoryAccessDto(
                                                        repository.getName(),
                                                        permission
                                                )
                                        );
                            }
                        }

                    }, executorService);

            futures.add(future);
        }

        CompletableFuture
                .allOf(futures.toArray(new CompletableFuture[0]))
                .join();

        AccessReportDto report = new AccessReportDto();
        report.setUserAccess(accessMap);

        return report;
    }

    private String getPermission(CollaboratorDto collaborator) {

        if (collaborator.getPermission().isAdmin()) {
            return "admin";
        }

        if (collaborator.getPermission().isPush()) {
            return "write";
        }

        return "read";
    }

    @PreDestroy
    public void shutdown() {
        executorService.shutdown();
    }
}