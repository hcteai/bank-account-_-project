package org.example.bankapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BankController {
    @FXML
    private TextField tfName;      // فیلد نام صاحب حساب
    @FXML
    private TextField tfInit;      // فیلد موجودی اولیه
    @FXML
    private TextField tfAmount;    // فیلد مبلغ واریز/برداشت

    @FXML
    private ListView<Account> listAccounts;   // لیست حساب‌ها
    @FXML
    private ListView<String> listHistory;    // تاریخچه تراکنش‌ها

    @FXML
    private Label lblOwner;    // نمایش نام صاحب حساب
    @FXML
    private Label lblBalance;  // نمایش موجودی
    @FXML
    private Label lblMessage;  // نمایش پیام خطا یا موفقیت

    // ── متغیرهای داخلی کنترلر ───────────────────────────────────────────────
    // ObservableList یعنی وقتی تغییر کنه ListView خودکار به‌روز می‌شه
    private ObservableList<Account> accounts = FXCollections.observableArrayList();
    private Account currentAccount = null;  // حساب انتخاب‌شده در لحظه

    // ── متد initialize ───────────────────────────────────────────────────────
    // JavaFX بعد از لود FXML این متد رو خودکار صدا می‌زنه
    // مثل سازنده برای کنترلره
    @FXML
    public void initialize() {
        // لیست حساب‌ها رو به ObservableList وصل می‌کنه
        listAccounts.setItems(accounts);

        // وقتی آیتمی از لیست انتخاب می‌شه، حساب اون رو لود کن
        listAccounts.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        currentAccount = newVal;
                        refreshDetail();
                        lblMessage.setText("");
                    }
                });
    }

    // ── رویداد دکمه "ساخت حساب" ─────────────────────────────────────────────
    // در FXML با onAction="#onCreateAccount" وصل شده
    @FXML
    public void onCreateAccount() {
        String name = tfName.getText().trim();
        String initStr = tfInit.getText().trim();

        // بررسی خالی نبودن فیلدها
        if (name.isEmpty() || initStr.isEmpty()) {
            showMsg("لطفاً همه فیلدها را پر کنید.", "red");
            return;
        }

        try {
            double init = Double.parseDouble(initStr);
            accounts.add(new Account(name, init));  // حساب جدید به لیست اضافه می‌شه
            tfName.clear();
            tfInit.clear();
            lblMessage.setText("");
        } catch (NumberFormatException e) {
            showMsg("موجودی را به عدد وارد کنید.", "red");
        }
    }

    // ── رویداد دکمه "واریز" ─────────────────────────────────────────────────
    @FXML
    public void onDeposit() {
        if (currentAccount == null) {
            showMsg("ابتدا حساب انتخاب کنید.", "red");
            return;
        }

        try {
            double amount = Double.parseDouble(tfAmount.getText());
            currentAccount.deposit(amount);
            refreshDetail();
            showMsg("واریز انجام شد.", "green");
            tfAmount.clear();
        } catch (NumberFormatException e) {
            showMsg("مبلغ را به عدد وارد کنید.", "red");
        }
    }

    // ── رویداد دکمه "برداشت" ────────────────────────────────────────────────
    @FXML
    public void onWithdraw() {
        if (currentAccount == null) {
            showMsg("ابتدا حساب انتخاب کنید.", "red");
            return;
        }

        try {
            double amount = Double.parseDouble(tfAmount.getText());

            if (currentAccount.withdraw(amount)) {
                refreshDetail();
                showMsg("برداشت انجام شد.", "green");
            } else {
                showMsg("موجودی کافی نیست!", "red");
            }
        } catch(NumberFormatException e){
            showMsg("موجودی را به عدد وارد کنید.", "red");
        }
    }

    @FXML
    public void onDelete() {
        if (currentAccount == null) {
            showMsg("ابتدا حساب انتخاب کنید.", "red");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "حساب " + currentAccount.getOwner() + " حذف شود؟",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("تأیید حذف");

        alert.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) {
                accounts.remove(currentAccount);
                currentAccount = null;

                lblOwner.setText("---");
                lblBalance.setText("---");
                listHistory.getItems().clear();
                showMsg("حساب حذف شد.", "gray");
            }
        });
    }

    private void refreshDetail() {
        lblOwner.setText(currentAccount.getOwner());
        lblBalance.setText(currentAccount.getBalance() + " تومان");
        listHistory.setItems(FXCollections.observableArrayList(currentAccount.getHistory()));
        listAccounts.refresh();
    }

    private void showMsg(String text, String color) {
        lblMessage.setStyle("-fx-text-fill: " + color + ";");
        lblMessage.setText(text);
    }
}