package com.emmaalmer.lecture.four.webflux;

import java.util.List;

public record ApiErrorResponse(int status, String error, List<ValidationError> errorDetailList) {
}
