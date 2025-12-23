package com.lego.minddroid;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for LCPMessage class - critical protocol validation
 */
public class LCPMessageTest {

    @Test
    public void testDirectCommandReplyConstant() {
        assertEquals((byte) 0x00, LCPMessage.DIRECT_COMMAND_REPLY);
    }

    @Test
    public void testDirectCommandNoReplyConstant() {
        assertEquals((byte) 0x80, LCPMessage.DIRECT_COMMAND_NOREPLY);
    }

    @Test
    public void testSystemCommandConstants() {
        assertEquals((byte) 0x01, LCPMessage.SYSTEM_COMMAND_REPLY);
        assertEquals((byte) 0x81, LCPMessage.SYSTEM_COMMAND_NOREPLY);
    }

    @Test
    public void testDirectCommands() {
        assertEquals((byte) 0x00, LCPMessage.START_PROGRAM);
        assertEquals((byte) 0x01, LCPMessage.STOP_PROGRAM);
        assertEquals((byte) 0x02, LCPMessage.PLAY_SOUND_FILE);
        assertEquals((byte) 0x03, LCPMessage.PLAY_TONE);
        assertEquals((byte) 0x04, LCPMessage.SET_OUTPUT_STATE);
        assertEquals((byte) 0x0B, LCPMessage.GET_BATTERY_LEVEL);
    }

    @Test
    public void testReplyCommandConstant() {
        assertEquals((byte) 0x02, LCPMessage.REPLY_COMMAND);
    }
}