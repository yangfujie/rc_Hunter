package com.example.notify.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TemplateUtil {
    private static final Pattern PATTERN = Pattern.compile("\\{\\{payload\\.(.*?)\\}\\}");

    public static String render(String template, String payloadJson, ObjectMapper mapper) {
        if (template == null || template.isEmpty()) return payloadJson;
        // 实际应从payloadJson中解析出Map，这里简化演示
        // 完整实现需将payloadJson转Map，然后替换
        // 此处仅示意
        Matcher m = PATTERN.matcher(template);
        StringBuffer sb = new StringBuffer();
        while (m.find()) {
            String key = m.group(1);
            // 从payload中取值（伪代码）
            m.appendReplacement(sb, "替换后的值");
        }
        m.appendTail(sb);
        return sb.toString();
    }
}