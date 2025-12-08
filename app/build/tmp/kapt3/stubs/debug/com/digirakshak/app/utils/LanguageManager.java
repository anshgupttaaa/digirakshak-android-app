package com.digirakshak.app.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/digirakshak/app/utils/LanguageManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "getCurrentLanguage", "Lcom/digirakshak/app/utils/LanguageManager$Language;", "getLanguageCode", "", "setLanguage", "", "language", "Language", "app_debug"})
public final class LanguageManager {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    
    public LanguageManager(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.digirakshak.app.utils.LanguageManager.Language getCurrentLanguage() {
        return null;
    }
    
    public final void setLanguage(@org.jetbrains.annotations.NotNull()
    com.digirakshak.app.utils.LanguageManager.Language language) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLanguageCode() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a\u00a8\u0006\u001b"}, d2 = {"Lcom/digirakshak/app/utils/LanguageManager$Language;", "", "code", "", "displayName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDisplayName", "ENGLISH", "HINDI", "PUNJABI", "TAMIL", "TELUGU", "KANNADA", "MALAYALAM", "BENGALI", "GUJARATI", "BHOJPURI", "HARYANVI", "MARATHI", "ODIA", "ASSAMESE", "URDU", "SANSKRIT", "KONKANI", "MANIPURI", "app_debug"})
    public static enum Language {
        /*public static final*/ ENGLISH /* = new ENGLISH(null, null) */,
        /*public static final*/ HINDI /* = new HINDI(null, null) */,
        /*public static final*/ PUNJABI /* = new PUNJABI(null, null) */,
        /*public static final*/ TAMIL /* = new TAMIL(null, null) */,
        /*public static final*/ TELUGU /* = new TELUGU(null, null) */,
        /*public static final*/ KANNADA /* = new KANNADA(null, null) */,
        /*public static final*/ MALAYALAM /* = new MALAYALAM(null, null) */,
        /*public static final*/ BENGALI /* = new BENGALI(null, null) */,
        /*public static final*/ GUJARATI /* = new GUJARATI(null, null) */,
        /*public static final*/ BHOJPURI /* = new BHOJPURI(null, null) */,
        /*public static final*/ HARYANVI /* = new HARYANVI(null, null) */,
        /*public static final*/ MARATHI /* = new MARATHI(null, null) */,
        /*public static final*/ ODIA /* = new ODIA(null, null) */,
        /*public static final*/ ASSAMESE /* = new ASSAMESE(null, null) */,
        /*public static final*/ URDU /* = new URDU(null, null) */,
        /*public static final*/ SANSKRIT /* = new SANSKRIT(null, null) */,
        /*public static final*/ KONKANI /* = new KONKANI(null, null) */,
        /*public static final*/ MANIPURI /* = new MANIPURI(null, null) */;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String code = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String displayName = null;
        
        Language(java.lang.String code, java.lang.String displayName) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getCode() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDisplayName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.digirakshak.app.utils.LanguageManager.Language> getEntries() {
            return null;
        }
    }
}