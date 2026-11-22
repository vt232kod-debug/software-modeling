package ua.ztu.mapz.materials;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import ua.ztu.mapz.common.DocumentFormat;
import ua.ztu.mapz.common.LanguageCode;
import ua.ztu.mapz.common.PageUnit;
import ua.ztu.mapz.common.Sha256;
import ua.ztu.mapz.common.StubNotImplementedException;
import ua.ztu.mapz.common.Utterance;

/**
 * Клас «Документ» з діаграми класів ЛР2 (models/Лаб2_діаграма_класів.puml).
 * Заготовка згенерована за моделлю; інфраструктурні й неозначені методи є явними заглушками.
 */
public class Document extends Material {
    private final DocumentFormat format;
    private final String content;
    private final List<Integer> pageStarts = new ArrayList<>();
    private final Sha256 fingerprint;
    private int currentPage;
    private PageUnit pageUnit;

    public Document(UUID id, String title, LanguageCode contentLanguage, DocumentFormat format, String content, Sha256 fingerprint) {
        super(id, title, contentLanguage);
        this.format = Objects.requireNonNull(format);
        this.content = Objects.requireNonNull(content);
        this.fingerprint = Objects.requireNonNull(fingerprint);
    }

    public DocumentFormat format() { return format; }
    public Sha256 fingerprint() { return fingerprint; }
    public int currentPage() { return currentPage; }
    public PageUnit pageUnit() { return pageUnit; }
    public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }
    public void setPageUnit(PageUnit pageUnit) { this.pageUnit = Objects.requireNonNull(pageUnit); }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    @Override
    public Iterable<Utterance> textSource() {
        throw new StubNotImplementedException("Заглушка Document.textSource: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public String page(int n) {
        throw new StubNotImplementedException("Заглушка Document.page: потребує сховища даних (поза межами фрагмента)");
    }

    /** Явна заглушка: потребує сховища даних (поза межами фрагмента). */
    public void changeLanguage(LanguageCode code) {
        throw new StubNotImplementedException("Заглушка Document.changeLanguage: потребує сховища даних (поза межами фрагмента)");
    }
}
