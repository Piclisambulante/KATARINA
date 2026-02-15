package com.javAi.demo.DTO;

import java.util.List;

public class WhatsappWebHookDto {

    public List<Entry> entry;

    public static class Entry {
        public List<Change> changes;
    }

    public static class Change {
        public Value value;
    }

    public static class Value {
        public List<Message> messages;
    }

    public static class Message {
        public String from;
        public Text text;
    }

    public static class Text {
        public String body;
    }
}
