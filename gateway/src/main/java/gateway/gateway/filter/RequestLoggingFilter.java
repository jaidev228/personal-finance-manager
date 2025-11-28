package gateway.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;

@Component
public class RequestLoggingFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long start = System.currentTimeMillis();
        ServerHttpRequest req = exchange.getRequest();
        String requestId = req.getHeaders().getFirst(CorrelationIdGlobalFilter.CORRELATION_ID_HEADER);

        log.info("INCOMING_REQUEST method={} path={} requestId={}", req.getMethod(), req.getURI().getPath(), requestId);

        return chain.filter(exchange).doOnSuccess(aVoid -> {
            long latency = System.currentTimeMillis() - start;
            int status = exchange.getResponse().getStatusCode() != null ? exchange.getResponse().getStatusCode().value() : 200;
            log.info("OUTGOING_RESPONSE status={} latencyMs={} requestId={}", status, latency, requestId);
        });
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
