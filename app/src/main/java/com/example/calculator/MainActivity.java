import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText display;

    double firstNumber = 0;
    double secondNumber = 0;

    String operator = "";
    boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2,
                R.id.btn3, R.id.btn4, R.id.btn5,
                R.id.btn6, R.id.btn7, R.id.btn8,
                R.id.btn9
        };

        for (int id : numberIds) {
            Button b = findViewById(id);

            b.setOnClickListener(v -> {
                String number = b.getText().toString();

                if (newNumber || display.getText().toString().equals("0")) {
                    display.setText(number);
                    newNumber = false;
                } else {
                    display.append(number);
                }
            });
        }
        Button dot = findViewById(R.id.btnDot);

        dot.setOnClickListener(v -> {
            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().toString().contains(".")) {
                display.append(".");
            }
        });
        setOperator(R.id.btnAdd, "+");
        setOperator(R.id.btnSubtract, "-");
        setOperator(R.id.btnMultiply, "*");
        setOperator(R.id.btnDivide, "/");
        Button equal = findViewById(R.id.btnEqual);

        equal.setOnClickListener(v -> calculate());
        Button clear = findViewById(R.id.btnC);

        clear.setOnClickListener(v -> {
            display.setText("0");
            firstNumber = 0;
            secondNumber = 0;
            operator = "";
            newNumber = true;
        });
        Button sign = findViewById(R.id.btnSign);

        sign.setOnClickListener(v -> {
            double value = getDisplayValue();
            value = -value;
            display.setText(format(value));
            newNumber = false;
        });

        Button percent = findViewById(R.id.btnPercent);

        percent.setOnClickListener(v -> {
            double value = getDisplayValue();
            value = value / 100;
            display.setText(format(value));
            newNumber = true;
        });
    }
    void setOperator(int id, String op) {
        Button button = findViewById(id);
        button.setOnClickListener(v -> {

            firstNumber = getDisplayValue();

            operator = op;

            newNumber = true;
        });
    }
    void calculate() {

        if (operator.isEmpty() || newNumber) {
            return;
        }

        secondNumber = getDisplayValue();

        double result = 0;

        switch (operator) {

            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "*":
                result = firstNumber * secondNumber;
                break;

            case "/":
                if (secondNumber == 0) {
                    display.setText("Cannot divide by 0");
                    operator = "";
                    newNumber = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        display.setText(format(result));

        firstNumber = result;
        operator = "";
        newNumber = true;
    }
    double getDisplayValue() {
        try {
            return Double.parseDouble(
                    display.getText().toString()
            );
        } catch (Exception e) {
            return 0;
        }
    }
    String format(double value) {

        if (value == (long) value) {
            return String.valueOf((long) value);
        }

        return String.valueOf(value);
    }
}
          
