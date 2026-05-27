package com.example.music_library;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.widget.VideoView;

public class MusicPlayerHelper {

    private static MediaPlayer mediaPlayer;

    /**
     * 播放音樂庫內建的 MP3
     */
    public static void playMusic(Context context) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        // 💡 這裡會直接抓取當前模組 res/raw 底下的 my_song 資源
        mediaPlayer = MediaPlayer.create(context, R.raw.sagu_palms_song);
        mediaPlayer.start();
    }

    /**
     * 停止播放音樂
     */
    public static void stopMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    /**
     * 讓傳入的 VideoView 播放內建的 MP4 影片
     */
    public static void playVideo(Context context, VideoView videoView) {
        // 💡 拼接出打包在庫裡面的影音資源路徑
        String videoPath = "android.resource://" + context.getPackageName() + "/" + R.raw.sagu_palms_song;
        Uri uri = Uri.parse(videoPath);

        videoView.setVideoURI(uri);
        videoView.start();
    }
}