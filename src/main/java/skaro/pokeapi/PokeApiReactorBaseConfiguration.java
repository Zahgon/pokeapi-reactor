package skaro.pokeapi;

import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.http.codec.json.Jackson2JsonDecoder;
import org.springframework.http.codec.json.Jackson2JsonEncoder;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import skaro.pokeapi.client.PokeApiEndpointRegistry;
import skaro.pokeapi.client.PokeApiEntityFactory;
import skaro.pokeapi.client.WebClientEntityFactory;

@Configuration
@Import(PokeApiReactorEndpointConfiguration.class)
public class PokeApiReactorBaseConfiguration {

    public static final String CONFIGURATION_PROPERTIES_PREFIX = "skaro.pokeapi";

    public static final String POKEAPI_WEBCLIENT_BEAN = "pokeapiWebClientBean";

    public static final String POKEAPI_JSON_DECODER_BEAN = "pokeapiDecoderBean";

    public static final String POKEAPI_JSON_ENCODER_BEAN = "pokeapiEncoderBean";

    @Bean
    @Valid
    @ConfigurationProperties(CONFIGURATION_PROPERTIES_PREFIX)
    public PokeApiConfigurationProperties pokeApiConfigurationProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(POKEAPI_JSON_DECODER_BEAN)
    public Jackson2JsonDecoder jsonDecoder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(POKEAPI_JSON_ENCODER_BEAN)
    public Jackson2JsonEncoder jsonEncoder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean(POKEAPI_WEBCLIENT_BEAN)
    public WebClient webClient(HttpClient httpClient, @Qualifier(POKEAPI_JSON_ENCODER_BEAN) Jackson2JsonEncoder encoder, @Qualifier(POKEAPI_JSON_DECODER_BEAN) Jackson2JsonDecoder decoder, PokeApiConfigurationProperties configurationProperties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Bean
    public PokeApiEntityFactory pokeApiEntityFactory(WebClient webClient, PokeApiEndpointRegistry registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
