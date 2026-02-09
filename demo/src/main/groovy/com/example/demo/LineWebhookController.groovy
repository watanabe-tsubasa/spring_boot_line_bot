package com.example.demo

import groovy.json.JsonSlurper
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class LineWebhookController {

    @Value('${line.channel-secret}')
    String channelSecret

    @Value('${line.channel-access-token}')
    String channelAccessToken

    @PostMapping("/webhook")
    ResponseEntity<String> callback(
        @RequestHeader("X-Line-Signature") String signature,
        @RequestBody String body
    ) {

        if (!LineSignatureValidator.validate(channelSecret, body, signature)) {
            return ResponseEntity.badRequest().build()
        }

        def json = new JsonSlurper().parseText(body)

        if (!json.events || json.events.isEmpty()) {
            return ResponseEntity.ok("ok")
        }

        def event = json.events[0]
        def replyToken = event.replyToken
        def text = event.message?.text

        if (replyToken && text) {
            LineReplyClient.reply(
                channelAccessToken,
                replyToken,
                text   // ← echo
            )
        }

        ResponseEntity.ok("ok")
    }
}
