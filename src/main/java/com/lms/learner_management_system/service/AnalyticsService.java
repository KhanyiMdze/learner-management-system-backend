package com.lms.learner_management_system.service;

import com.lms.learner_management_system.dto.DownloadsPerSchoolResponse;
import com.lms.learner_management_system.dto.PopularResourceResponse;
import com.lms.learner_management_system.dto.TeacherEngagementResponse;
import com.lms.learner_management_system.repository.DownloadEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final DownloadEventRepository downloadEventRepository;

    public List<DownloadsPerSchoolResponse> downloadsPerSchool() {
        return downloadEventRepository.countDownloadsPerSchool();
    }

    public List<PopularResourceResponse> popularResources() {
        return downloadEventRepository.findPopularResources();
    }

    public List<TeacherEngagementResponse> teacherEngagement() {
        return downloadEventRepository.findTeacherEngagementBySchool();
    }

    public String exportCsv() {
        StringBuilder sb = new StringBuilder();
        sb.append("School ID,School Name,Total Downloads\n");
        for (DownloadsPerSchoolResponse row : downloadsPerSchool()) {
            sb.append(row.getSchoolId()).append(",")
                    .append(escape(row.getSchoolName())).append(",")
                    .append(row.getTotalDownloads()).append("\n");
        }
        return sb.toString();
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("\"", "\"\"");
    }
}