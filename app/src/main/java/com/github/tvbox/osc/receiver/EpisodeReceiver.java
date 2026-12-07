package com.github.tvbox.osc.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.github.tvbox.osc.ui.activity.DetailActivity;
import com.github.tvbox.osc.util.AppManager;

/**
 * Jumps to an episode the voice assistant asked for.
 *
 * Xiaomi's assistant resolves "第三集" to {@code opt: INDEX, detail: |index|3} rather than to a
 * playback instruction: its Selector picks a row in a list, which a media key cannot express. So
 * the number is handed to the detail screen, which owns the episode list, instead of being sent
 * as a key. One-based, as the viewer says it.
 *
 * Aerial sends this after reading the assistant's log; see VoiceRemote.selectEpisode there.
 */
public class EpisodeReceiver extends BroadcastReceiver {
    public static final String ACTION = "com.github.tvbox.osc.jun.action.SELECT_EPISODE";
    public static final String EXTRA_INDEX = "index";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!ACTION.equals(intent.getAction())) return;
        int index = intent.getIntExtra(EXTRA_INDEX, 0);
        if (index <= 0) return;
        DetailActivity detail = (DetailActivity) AppManager.getInstance().getActivity(DetailActivity.class);
        if (detail != null) {
            // Zero-based here: the viewer counts episodes from one, the list does not.
            detail.selectEpisodeForVoice(index - 1);
        }
    }
}
