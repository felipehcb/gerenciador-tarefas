package com.felipe.gerenciadortarefas.config;

import com.felipe.gerenciadortarefas.model.Priority;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToPriorityConverter implements Converter<String, Priority> {
    @Override
    public Priority convert(String source){
        if (source == null) return null;
        return Priority.valueOf(source.trim().toUpperCase());
    }
}
