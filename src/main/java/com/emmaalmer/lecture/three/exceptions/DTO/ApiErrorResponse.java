package com.emmaalmer.lecture.three.exceptions.DTO;

import java.util.List;

public record ApiErrorResponse(int status, String error, List<ValidationError> errorDetailList) {
}
