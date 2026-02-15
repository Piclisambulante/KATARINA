package com.javAi.demo.Controller;

import org.springframework.web.bind.annotation.*;

import com.javAi.demo.DTO.IncomingMessageDTO;
import com.javAi.demo.DTO.WhatsappWebHookDto;
import com.javAi.demo.Service.WhatsAppService;

@RestController
@RequestMapping("/webhook/whatsapp")
public class WhatsAppWebHookController {

    private final WhatsAppService service;

    public WhatsAppWebHookController(WhatsAppService service) {
        this.service = service;
    }

    @GetMapping
    public String verify(
            @RequestParam("hub.mode") String mode,
            @RequestParam("hub.challenge") String challenge,
            @RequestParam("hub.verify_token") String verifyToken
    ) {
        if ("subscribe".equals(mode)
                && verifyToken.equals(System.getenv("WHATSAPP_VERIFY_TOKEN"))) {
            return challenge;
        }
        return "Erro";
    }

    @PostMapping
    public void receive(@RequestBody WhatsappWebHookDto payload) {

        var msg = payload.entry.get(0)
                .changes.get(0)
                .value.messages.get(0);

        service.handleIncomingMessage(
                msg.from,
                msg.text.body
        );
    }
}
