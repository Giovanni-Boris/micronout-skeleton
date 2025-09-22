package example.micronaut.validator;

import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.event.annotation.EventListener;
import io.r2dbc.spi.ConnectionFactory;
import jakarta.inject.Singleton;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;


@Singleton
@Slf4j
public final class DatabaseStartupValidator {

    private final ConnectionFactory connectionFactory;

    public DatabaseStartupValidator(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @EventListener
    public void onStartup(StartupEvent event) {
        log.info("🔍 Validando conexión a base de datos durante startup...");

        Mono.from(connectionFactory.create())
                .flatMap(connection ->
                        Mono.from(connection.createStatement("SELECT 1").execute())
                                .doOnNext(result -> {
                                    log.info("✅ Conexión a BD validada exitosamente");
                                    connection.close();
                                })
                )
                .doOnError(error -> {
                    log.error("❌ CRÍTICO: No se puede conectar a la base de datos");
                    log.error("   Error: {}", error.getMessage());
                    log.error("   El servicio NO puede funcionar sin base de datos");
                    // ⚡ Esto causará que el servicio falle
                    throw new RuntimeException("Fallo crítico: Base de datos no disponible", error);
                })
                .block(); // ⚡ Bloquea hasta que se complete la validación
    }
}