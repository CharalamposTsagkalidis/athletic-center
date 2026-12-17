package com.example.athleticcenter.athleticcenter.helper;

import java.time.LocalDateTime;

public enum CourtType {
    TENNIS{
        @Override
        public String toString() {
            return "tennis";
        }
    },
    FOOTBALL{
        @Override
        public String toString() {
            return "football";
        }
    },
    BASKETBALL{
        @Override
        public String toString() {
            return "basketball";
        }
    }
}
