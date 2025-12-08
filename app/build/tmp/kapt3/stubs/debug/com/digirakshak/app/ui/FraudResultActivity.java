package com.digirakshak.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J(\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/digirakshak/app/ui/FraudResultActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/digirakshak/app/databinding/ActivityFraudResultBinding;", "displayResult", "", "score", "", "riskLevel", "Lcom/digirakshak/app/utils/FraudDetection$RiskLevel;", "reasons", "", "", "sender", "body", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "updateAnalytics", "app_debug"})
public final class FraudResultActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.digirakshak.app.databinding.ActivityFraudResultBinding binding;
    
    public FraudResultActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void displayResult(int score, com.digirakshak.app.utils.FraudDetection.RiskLevel riskLevel, java.util.List<java.lang.String> reasons, java.lang.String sender, java.lang.String body) {
    }
    
    private final void updateAnalytics(int score, com.digirakshak.app.utils.FraudDetection.RiskLevel riskLevel, java.util.List<java.lang.String> reasons) {
    }
}