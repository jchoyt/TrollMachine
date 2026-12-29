package com.asharpminer.trollmachine;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.junit.Test;

import static com.asharpminer.trollmachine.PlayerChatListener.shouldGrantHelp;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PlayerChatListenerTest {

    @Test
    public void helpListensAfterChatModerationAndSkipsCancelledMessages() throws NoSuchMethodException {
        EventHandler handler = PlayerChatListener.class.getMethod("onHelp", AsyncPlayerChatEvent.class)
                .getAnnotation(EventHandler.class);
        assertTrue(handler.priority() == EventPriority.MONITOR);
        assertTrue(handler.ignoreCancelled());
    }

    @Test
    public void helpIsAWholeWordRegardlessOfCaseOrPunctuation() {
        assertTrue(shouldGrantHelp("Please HELP!", false, new FixedRandom(0.049)));
        assertFalse(shouldGrantHelp("helpful", false, new FixedRandom(0.0)));
        assertFalse(shouldGrantHelp("unhelpful", false, new FixedRandom(0.0)));
    }

    @Test
    public void regularPlayersMustRollBelowFivePercent() {
        assertFalse(shouldGrantHelp("help", false, new FixedRandom(0.05)));
        assertFalse(shouldGrantHelp("help help", false, new FixedRandom(0.9)));
    }

    @Test
    public void guaranteedPlayersStillHaveToAskForHelp() {
        assertTrue(shouldGrantHelp("Help me!", true, new FixedRandom(0.99)));
        assertFalse(shouldGrantHelp("Hello", true, new FixedRandom(0.0)));
    }
}
