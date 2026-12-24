package io.github.romolotok29.deliveryplatform.util;

import io.github.romolotok29.deliveryplatform.account.dto.EditAccountProfileRequest;
import io.github.romolotok29.deliveryplatform.account.entity.Role;
import io.github.romolotok29.deliveryplatform.account.entity.User;
import io.github.romolotok29.deliveryplatform.email_verification.entity.EmailVerificationToken;
import io.github.romolotok29.deliveryplatform.registration.dto.SignUpRequest;
import net.datafaker.Faker;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public final class TestDataFactory {

    public static final Faker FAKER = new Faker();

    public static User createUserEntity() {

        return User.builder()
                .fullName(FAKER.name().fullName())
                .emailAddress(FAKER.internet().safeEmailAddress()) // unique = true
                .password(FAKER.credentials().password())
                .phoneNumber(FAKER.phoneNumber().phoneNumberNational()) // unique = true
                .role(Role.USER)
                .build();
    }

    public static EmailVerificationToken createEmailVerificationToken() {

        return EmailVerificationToken.builder()
                .tokenHash(UUID.randomUUID().toString())
                .user(createUserEntity())
                .expiresAt(Instant.now().plus(15, ChronoUnit.MINUTES))
                .build();
    }

    public static EmailVerificationToken createExpiredEmailVerificationToken() {

        return EmailVerificationToken.builder()
                .tokenHash(UUID.randomUUID().toString())
                .user(createUserEntity())
                .expiresAt(Instant.now().minus(5, ChronoUnit.MINUTES))
                .build();
    }

    public static SignUpRequest createValidRegistrationRequest() {

        String password = FAKER.credentials().password(
                8, 18, true, true, true
        );

        return SignUpRequest.builder()
                .fullName(FAKER.name().fullName())
                .emailAddress(FAKER.internet().emailAddress())
                .phoneNumber(FAKER.phoneNumber().phoneNumberInternational())
                .password(password)
                .confirmPassword(password)
                .build();
    }

    public static SignUpRequest createInvalidRegistrationRequest() {

        String password = FAKER.credentials().password();

        return SignUpRequest.builder()
                .fullName(FAKER.name().fullName())
                .emailAddress(FAKER.internet().emailAddress())
                .phoneNumber(FAKER.phoneNumber().phoneNumberInternational())
                .password(password)
                .confirmPassword(password)
                .build();
    }

    public static EditAccountProfileRequest createEditProfileRequest() {

        return EditAccountProfileRequest.builder()
                .phoneNumber(FAKER.name().fullName())
                .build();
    }

}
