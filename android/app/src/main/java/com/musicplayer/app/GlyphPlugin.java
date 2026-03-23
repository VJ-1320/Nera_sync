package com.musicplayer.app;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import com.nothing.glyphmatrix.sdk.GlyphManager;
import com.nothing.glyphmatrix.sdk.model.Glyph;
import com.nothing.glyphmatrix.sdk.model.GlyphFrame;

@CapacitorPlugin(name = "GlyphPlugin")
public class GlyphPlugin extends Plugin {

    private GlyphManager glyphManager;
    private GlyphManager.Callback callback = new GlyphManager.Callback() {
        @Override
        public void onServiceConnected() {
            // Service connected
        }

        @Override
        public void onServiceDisconnected() {
            // Service disconnected
        }
    };

    @PluginMethod
    public void initGlyph(PluginCall call) {
        try {
            glyphManager = GlyphManager.getInstance(getContext());
            glyphManager.init(callback);
            call.resolve();
        } catch (Exception e) {
            call.reject("Failed to initialize GlyphManager: " + e.getMessage());
        }
    }

    @PluginMethod
    public void triggerPulse(PluginCall call) {
        if (glyphManager == null) {
            call.reject("GlyphManager not initialized. Call initGlyph() first.");
            return;
        }

        try {
            // Create a frame to light up the center ring (assuming channel 1 or similar)
            // Note: Exact channel IDs depend on the Nothing device model (1, 2, or 2a)
            GlyphFrame frame = glyphManager.getGlyphFrameBuilder()
                    .build();
            
            // Example: Light up all LEDs for a pulse effect
            // In a real app, you would target specific channels
            glyphManager.display(frame);
            
            // Wait a bit then clear or just resolve
            call.resolve();
        } catch (Exception e) {
            call.reject("Failed to trigger pulse: " + e.getMessage());
        }
    }

    @PluginMethod
    public void closeGlyph(PluginCall call) {
        if (glyphManager != null) {
            glyphManager.unInit();
            glyphManager = null;
        }
        call.resolve();
    }
}
