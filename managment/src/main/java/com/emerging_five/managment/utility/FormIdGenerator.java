package com.emerging_five.managment.utility;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FormIdGenerator {
    public String generateFormId(List<String> existingIds) {
        String prefix = "FORM-";

        int nextSequence = existingIds.stream()
                .filter(id -> id.startsWith(prefix))
                .map(id -> Integer.parseInt(id.substring(prefix.length())))
                .max(Integer::compare)
                .orElse(0) + 1;

        return prefix + nextSequence;
    }
}
