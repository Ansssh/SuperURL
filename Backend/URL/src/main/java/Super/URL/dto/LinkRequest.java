package Super.URL.dto;

import java.time.Instant;

public record LinkRequest (
    String longUrl,
    Instant expiresAt
){}
