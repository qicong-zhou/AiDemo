package org.example.aidemo.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class AiUtils {

    private static final Logger log = LoggerFactory.getLogger(AiUtils.class);

    @Value("${deepseek.api.key}")
    private String key;

    //清洗ai提供的数据
    private String cleanTags(String raw) {
        if (raw == null || raw.isBlank()) {
            return "";
        }


        String s = raw.replaceAll("[，、；;：:|/\\s]+", ",");


        Set<String> tags = new LinkedHashSet<>();
        for (String part : s.split(",")) {
            String t = part.replaceAll("[^\\u4e00-\\u9fa5a-zA-Z0-9]", "");
            if (!t.isEmpty() && t.length() <= 8 && tags.size() < 3) {
                tags.add(t);
            }
        }
        return String.join(",", tags);
    }


    public String aiGetTag(String title,String content) {

        try {
            HttpClient client = HttpClient.newHttpClient();
            String text = content;
            if (text == null) {
                text = "";
            }
            String prompt = "请阅读备忘录，提取不超过3个标签，用英文逗号隔开，禁止输出废话。示例：工作,生活,天气。内容：" + title + "，" + text;
            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> message = Map.of(
                    "role", "user",
                    "content", prompt);
            Map<String, Object> body = Map.of(
                    "model", "deepseek-chat",
                    "messages", List.of(message));

            String jsonBody = mapper.writeValueAsString(body);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.deepseek.com/chat/completions"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + key)
                    .timeout(Duration.ofSeconds(8))
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode root = mapper.readTree(response.body());
            String aiReply = root.get("choices").get(0).get("message").get("content").asString();
            return cleanTags(aiReply);
        }catch(Exception e){
            log.warn("AI 打标签失败，降级为空标签：{}", e.toString());
            return "";
        }
    }
}
