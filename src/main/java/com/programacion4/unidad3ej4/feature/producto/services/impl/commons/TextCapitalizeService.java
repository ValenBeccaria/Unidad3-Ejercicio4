package com.programacion4.unidad3ej4.feature.producto.services.impl.commons;

import org.springframework.stereotype.Service;
import com.programacion4.unidad3ej4.feature.producto.services.interfaces.commons.ITextCapitalizeService;

@Service
public class TextCapitalizeService implements ITextCapitalizeService {

    @Override
    public String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }
}