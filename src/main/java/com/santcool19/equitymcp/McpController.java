package com.santcool19.equitymcp;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class McpController {

    private final EquityRepository equityRepository;
    private final MessageRepository messageRepository;

    public McpController(EquityRepository equityRepository, MessageRepository messageRepository) {
        this.equityRepository = equityRepository;
        this.messageRepository = messageRepository;
    }

    @GetMapping("/equities")
    public List<Equity> listEquities() {
        return equityRepository.findAll();
    }

    @GetMapping("/equities/{symbol}")
    public ResponseEntity<Equity> getEquity(@PathVariable String symbol) {
        return equityRepository.findById(symbol.toUpperCase())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // MCP messaging endpoints
    @PostMapping("/mcp/send")
    public Message sendMessage(@RequestBody Message msg) {
        msg.setDelivered(false);
        return messageRepository.save(msg);
    }

    @GetMapping("/mcp/poll")
    public List<Message> poll(@RequestParam String recipient) {
        List<Message> messages = messageRepository.findByRecipientAndDeliveredFalse(recipient);
        // mark delivered
        List<Long> ids = messages.stream().map(Message::getId).collect(Collectors.toList());
        ids.forEach(messageRepository::markDelivered);
        messages.forEach(m -> m.setDelivered(true));
        return messages;
    }

    @GetMapping("/mcp/messages")
    public List<Message> allMessages() {
        return messageRepository.findAll();
    }
}

