package com.example.catpuccino;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Toast;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends AppCompatActivity {

    int quantity = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Логика кнопки ПЛЮС
    public void increment(View view) {
        if (quantity >= 100) {
            // Если 100 или больше, показываем сообщение и выходим из метода
            Toast.makeText(this, "Вы не можете заказать больше 100 чашек кофе", Toast.LENGTH_SHORT).show();
            return;
        }

        quantity = quantity + 1;
        display(quantity);
    }

    // Логика кнопки МИНУС
    public void decrement(View view) {
        if (quantity <= 1) {
            // Если 1 или меньше, показываем сообщение и выходим из метода
            Toast.makeText(this, "Вы не можете заказать меньше 1 чашки кофе", Toast.LENGTH_SHORT).show();
            return;
        }

        quantity = quantity - 1;
        display(quantity);
    }

    // Собираем новый текст для заказа
    public void submitOrder(View view) {
        // 1. Получаем имя
        EditText nameField = (EditText) findViewById(R.id.edtText1);
        String name = nameField.getText().toString();

        // 2. Получаем состояние чекбоксов
        CheckBox whippedCreamCheckBox = (CheckBox) findViewById(R.id.whipped_cream_checkbox);
        boolean hasWhippedCream = whippedCreamCheckBox.isChecked();

        CheckBox chocolateCheckBox = (CheckBox) findViewById(R.id.chocolate_checkbox);
        boolean hasChocolate = chocolateCheckBox.isChecked();

        // 3. Вычисляем цену, передавая туда состояния чекбоксов
        int price = calculatePrice(hasWhippedCream, hasChocolate);

        // 4. Формируем итоговое сообщение
        String priceMessage = "Name: " + name;
        priceMessage += "\nAdd whipped cream? " + hasWhippedCream;
        priceMessage += "\nAdd chocolate? " + hasChocolate;
        priceMessage += "\nQuantity: " + quantity;
        priceMessage += "\nTotal: $" + price;
        priceMessage += "\nThank you!";

        // 5. Инициализируем интент для отправки письма
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); // Указываем, что хотим открыть именно почтовые приложения
        intent.putExtra(Intent.EXTRA_SUBJECT, "Just Java order for " + name); // Тема письма
        intent.putExtra(Intent.EXTRA_TEXT, priceMessage); // Текст заказа

        // 6. Проверяем, есть ли на устройстве почтовое приложение, и запускаем его
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }

        // displayMessage(priceMessage); // Этот метод закомментирован, как просили
    }

    private int calculatePrice(boolean addWhippedCream, boolean addChocolate) {
        int basePrice = 5; // Базовая цена чашки

        if (addWhippedCream) {
            basePrice = basePrice + 1; // +1$ за сливки
        }
        if (addChocolate) {
            basePrice = basePrice + 2; // +2$ за шоколад
        }

        return quantity * basePrice;
    }

    private void display(int number) {
        TextView quantityTextView = (TextView) findViewById(R.id.quantity_text_view);
        quantityTextView.setText("" + number);
    }

    // Обновили имя переменной и ID, чтобы они совпадали с макетом
    private void displayMessage(String message) {
        TextView orderSummaryTextView = (TextView) findViewById(R.id.order_summary_text_view);
        orderSummaryTextView.setText(message);
    }
}