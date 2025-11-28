
package gateway.gateway.filter;

import java.util.Optional;
import java.util.UUID;

import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;

@Component
public class CorrelationIdGlobalFilter implements GlobalFilter, Ordered {

    public static final String CORRELATION_ID_HEADER = "X-Request-Id";
    public static final String MDC_CORRELATION_ID = "requestId";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String incoming = exchange.getRequest().getHeaders().getFirst(CORRELATION_ID_HEADER);
        String correlationId = Optional.ofNullable(incoming).orElse(UUID.randomUUID().toString());


        ServerWebExchange mutated = exchange.mutate()
                .request(r -> r.headers(h -> h.set(CORRELATION_ID_HEADER, correlationId)))
                .build();


        return chain.filter(mutated)
                .contextWrite(ctx -> ctx.put(MDC_CORRELATION_ID, correlationId))
                .doOnEach(signal -> {});
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
