package shakhzod.oken.Backend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import shakhzod.oken.Backend.security.CustomUserDetails;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/me")
    public Object me(@AuthenticationPrincipal CustomUserDetails userDetails) {
        if (userDetails == null) return "anonymous";
        return new java.util.HashMap<String, Object>() {{
            put("email", userDetails.getUsername());
            put("displayName", userDetails.getDisplayName());
            put("authorities", userDetails.getAuthorities());
        }};
    }
}
