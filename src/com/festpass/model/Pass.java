package com.festpass.model;

import java.time.LocalDateTime;

public record Pass(String code, int registrationId, LocalDateTime issuedAt) { }
