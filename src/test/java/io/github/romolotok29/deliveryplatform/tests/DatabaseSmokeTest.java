package io.github.romolotok29.deliveryplatform.tests;

import io.github.romolotok29.deliveryplatform.base.AbstractDataJpaTest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class DatabaseSmokeTest extends AbstractDataJpaTest {

    @Test
    public void shouldUseRealPostgresTest() {

        Object version = tem.getEntityManager()
                .createNativeQuery("select version()")
                .getSingleResult();

        assertThat(version.toString()).contains("PostgreSQL");
    }

}