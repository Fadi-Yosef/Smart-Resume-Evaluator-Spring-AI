package com.fadi.springai.privacy;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PiiRedactionServiceTest {

    private final PiiRedactionService service = new PiiRedactionService();

    @Test
    void redactsEmailPhoneAddressAndPersonalIdentityNumber() {
        String resume = """
                Jane Doe
                jane.doe@example.com
                +46 70 123 45 67
                Storgatan 12
                111 22 Stockholm
                Personnummer: 900101-1234
                Java developer with Spring Boot experience.
                """;

        String redacted = service.redact(resume);

        assertThat(redacted).doesNotContain("jane.doe@example.com");
        assertThat(redacted).doesNotContain("+46 70 123 45 67");
        assertThat(redacted).doesNotContain("Storgatan 12");
        assertThat(redacted).doesNotContain("111 22");
        assertThat(redacted).doesNotContain("900101-1234");
        assertThat(redacted).contains(PiiRedactionService.REDACTED);
        assertThat(redacted).contains("Java developer with Spring Boot experience.");
    }

    @Test
    void keepsSkillsWhenContactDetailsAreOnTheSameLine() {
        String resume = "Jane Doe, Java developer with Spring Boot and PostgreSQL. jane@example.com +46 70 123 45 67 Storgatan 12";

        String redacted = service.redact(resume);

        assertThat(redacted).contains("Spring Boot");
        assertThat(redacted).contains("PostgreSQL");
        assertThat(redacted).doesNotContain("jane@example.com");
        assertThat(redacted).doesNotContain("Storgatan 12");
    }
}
