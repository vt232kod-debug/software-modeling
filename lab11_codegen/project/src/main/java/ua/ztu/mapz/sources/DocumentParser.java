package ua.ztu.mapz.sources;

import java.util.List;
import ua.ztu.mapz.common.DocumentFormat;
import ua.ztu.mapz.common.FileRef;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.materials.Document;

/**
 * Інтерфейс «ПарсерДокумента» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 */
public interface DocumentParser {
    boolean supports(DocumentFormat format);
    Document parse(FileRef file);
    List<Integer> splitIntoPages(String text);
    LanguageCode detectLanguage(String text);
}
