package com.taoufik.jwtsdia.dto;

/**
 * @author
 **/
public record LoginRequest(
        String email,
        String password
) {
}
