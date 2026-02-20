package com.example.testtask;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Component
public class YandexSpellerClient {

    // Клиент для вызова Яндекс Speller checkTexts (POST).
    private static final String URL = "https://speller.yandex.net/services/spellservice.json/checkTexts";
    private final WebClient webClient = WebClient.builder().build();

    public List<List<YandexSpellerError>> checkTexts(Language lang, int options, List<String> texts) {
        // Формируем form-data: lang, options и несколько параметров text (по одному на каждый chunk).
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("lang", lang.yandexCode());
        form.add("options", String.valueOf(options));
        for (String t : texts) {
            form.add("text", t);
        }

        // Получаем: List (по chunk) -> внутри список ошибок для chunk.
        return webClient.post()
                .uri(URL)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .accept(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromFormData(form))
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<List<YandexSpellerError>>>() {})
                .block();
    }
}