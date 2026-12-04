package dev.sivalabs.helpdesk.config;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
class ThemeAdvice {

    private final @Nullable String theme;

    ThemeAdvice(@Value("${app.theme:#{null}}") @Nullable String theme) {
        this.theme = theme;
    }

    @ModelAttribute("theme")
    @Nullable
    String theme() {
        return theme;
    }
}
