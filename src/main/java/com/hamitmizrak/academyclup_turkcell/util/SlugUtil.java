package com.hamitmizrak.academyclup_turkcell.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public final class SlugUtil {

    // Sadece ASCII harf/rakam ve tire kalsın (alt çizgi dahil diğer her şey temizlenecek)
    private static final Pattern NONLATIN = Pattern.compile("[^A-Za-z0-9-]");
    // Tüm boşluk karakterleri ve alt çizgileri tek tireye çevir
    private static final Pattern WHITESPACE_OR_UNDERSCORE = Pattern.compile("[\\s_]+");
    // Baş ve sondaki fazlalık tireleri kes
    private static final Pattern EDGES_DASHES = Pattern.compile("(^-|-$)");
    // Unicode aksan/şapka vb. birleşik karakterleri silmek için
    private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    private SlugUtil() {}

    public static String toSlug(String input) {
        if (input == null) return null;

        // 1) Boşluk/alt çizgiyi tire yap
        String step1 = WHITESPACE_OR_UNDERSCORE.matcher(input.trim()).replaceAll("-");

        // 2) Unicode normalizasyonu + birleşik işaretleri temizle
        String normalized = Normalizer.normalize(step1, Normalizer.Form.NFD);
        normalized = COMBINING_MARKS.matcher(normalized).replaceAll("");

        // 3) Türkçe harfleri ASCII'ye indirgeme (manuel düzeltmeler)
        normalized = normalized
                .replace("ç","c").replace("Ç","c")
                .replace("ğ","g").replace("Ğ","g")
                .replace("ı","i").replace("İ","i")
                .replace("ö","o").replace("Ö","o")
                .replace("ş","s").replace("Ş","s")
                .replace("ü","u").replace("Ü","u");

        // 4) ASCII dışı ve tire dışındaki karakterleri at
        String slug = NONLATIN.matcher(normalized).replaceAll("");

        // 5) Birden fazla tireyi teke indir, baş/son tireyi kes, lower-case yap
        slug = slug.replaceAll("-+", "-").toLowerCase(Locale.ROOT);
        slug = EDGES_DASHES.matcher(slug).replaceAll("");

        return slug;
    }
}
