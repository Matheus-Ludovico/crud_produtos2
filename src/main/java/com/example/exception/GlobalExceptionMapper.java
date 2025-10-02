package com.example.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.NotFoundException;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {

        if (exception instanceof NotFoundException) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(createErrorResponse("Recurso não encontrado", exception.getMessage()))
                    .build();
        }

        if (exception instanceof ConstraintViolationException) {
            ConstraintViolationException cve = (ConstraintViolationException) exception;

            Map<String, String> violations = cve.getConstraintViolations()
                    .stream()
                    .collect(Collectors.toMap(
                            violation -> getFieldName(violation),
                            ConstraintViolation::getMessage
                    ));

            ErrorResponse errorResponse = new ErrorResponse(
                    "Dados de entrada inválidos",
                    "Erro de validação",
                    violations
            );

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(errorResponse)
                    .build();
        }

        if (exception instanceof IllegalArgumentException) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(createErrorResponse("Argumento inválido", exception.getMessage()))
                    .build();
        }

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(createErrorResponse("Erro interno do servidor", "Ocorreu um erro inesperado"))
                .build();
    }

    private ErrorResponse createErrorResponse(String error, String message) {
        return new ErrorResponse(error, message, null);
    }

    private String getFieldName(ConstraintViolation<?> violation) {
        String propertyPath = violation.getPropertyPath().toString();
        return propertyPath.substring(propertyPath.lastIndexOf('.') + 1);
    }
}