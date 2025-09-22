package example.micronaut.config;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.MutableHttpResponse;
import io.micronaut.http.annotation.Filter;
import io.micronaut.http.filter.HttpServerFilter;
import io.micronaut.http.filter.ServerFilterChain;
import org.reactivestreams.Publisher;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Filter(Filter.MATCH_ALL_PATTERN)
@Singleton
public class RequestLoggingFilter implements HttpServerFilter {

    private static final Logger LOG = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    public Publisher<MutableHttpResponse<?>> doFilter(HttpRequest<?> request, ServerFilterChain chain) {
        LOG.info("Incoming Request: {} {} from {}", request.getMethod(), request.getUri(), request.getRemoteAddress());
        // You can also log headers, body (with caution for performance/size), etc.
        // For example: LOG.debug("Headers: {}", request.getHeaders());

        return chain.proceed(request);
    }
}