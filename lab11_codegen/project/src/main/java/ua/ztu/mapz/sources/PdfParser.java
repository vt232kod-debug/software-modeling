package ua.ztu.mapz.sources;

import java.util.ArrayList;
import java.util.List;
import ua.ztu.mapz.common.DocumentFormat;
import ua.ztu.mapz.common.FileRef;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.materials.Document;

/**
 * Клас «ПарсерPDF» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class PdfParser implements DocumentParser {
    private int maxSizeMb;
    private boolean hasTextLayer;
    private final List<Integer> originalPageBounds = new ArrayList<>();

    @Override
    public boolean supports(DocumentFormat format) { return format == DocumentFormat.PDF; }

    /** Явна заглушка: потребує читання файлів і PDF-бібліотеки. */
    @Override
    public Document parse(FileRef file) {
        throw new StubNotImplementedException("Заглушка PdfParser.parse: потребує читання файлів і PDF-бібліотеки");
    }

    /** Явна заглушка: потребує PDF-бібліотеки. */
    @Override
    public List<Integer> splitIntoPages(String text) {
        throw new StubNotImplementedException("Заглушка PdfParser.splitIntoPages: потребує PDF-бібліотеки");
    }

    /** Явна заглушка: потребує визначника мови. */
    @Override
    public LanguageCode detectLanguage(String text) {
        throw new StubNotImplementedException("Заглушка PdfParser.detectLanguage: потребує визначника мови");
    }
}
