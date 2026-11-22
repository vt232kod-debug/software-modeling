package ua.ztu.mapz.sources;

import ua.ztu.mapz.common.Handler;
import ua.ztu.mapz.common.PanelLayout;
import ua.ztu.mapz.common.Player;
import ua.ztu.mapz.common.WordSource;
import ua.ztu.mapz.reference.Transcript;

/**
 * Інтерфейс «ДжерелоСубтитрів» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 */
public interface SubtitleSource {
    Player findPlayer();
    void observeNavigation(Handler handler);
    void hideNativeSubtitles(boolean flag);
    Transcript fetchTrack();
    WordSource buildWordSource(long positionMs);
    PanelLayout panelLayout();
}
