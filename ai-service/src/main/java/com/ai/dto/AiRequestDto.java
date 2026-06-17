/*
 * Author: Srikar Akula
 * Project: DoConnect
 * Description: DTO class for AI request data
 * Created Date: 17-06-2026
 */

package com.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Lombok annotation to generate getters, setters, toString, etc.
//@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

// DTO used to receive input data for AI request
public class AiRequestDto {

    // Title of the question
    private String title;

    // Description of the question
    private String description;
}