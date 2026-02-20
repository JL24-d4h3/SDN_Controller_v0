package org.sdn_controller_for_mobile.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.sdn_controller_for_mobile.controller.MqttGateway;

@RestController
@RequestMapping("/network/events")
public class NetworkController {

    @Autowired
    private MqttGateway mqttGateway;

    @PostMapping("/trigger")
    public ResponseEntity<String> detectEvent() {
        // Lógica SDN: Si se detecta este evento, ordena encender el WiFi
        System.out.println("--> ¡Evento de red detectado! Enviando orden MQTT...");
        mqttGateway.sendToMqtt("ON", "dispositivo/wifi");
        return ResponseEntity.ok("Evento procesado y orden enviada");
    }
}

