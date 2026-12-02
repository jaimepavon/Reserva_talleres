
package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etResultado;
    private TextView tvOperacion;

    private Button btn0;
    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btn4;
    private Button btn5;
    private Button btn6;
    private Button btn7;
    private Button btn8;
    private Button btn9;

    private Button btnSumar;
    private Button btnRestar;
    private Button btnMultiplicar;
    private Button btnDividir;
    private Button btnIgual;
    private Button btnBorrar;
    private Button btnDecimal;
    private Button btnCambiarSigno;
    private Button btnPorcentaje;

    private double primerNumero = 0;
    private String operador = "";
    private boolean nuevoNumero = true;
    private boolean resultadoFinal = false;

    private DecimalFormat formato =
            new DecimalFormat(
                    "0.########",
                    DecimalFormatSymbols.getInstance(Locale.US)
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etResultado = findViewById(R.id.etResultado);
        tvOperacion = findViewById(R.id.tvOperacion);

        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        btnIgual = findViewById(R.id.btnIgual);
        btnBorrar = findViewById(R.id.btnBorrar);
        btnDecimal = findViewById(R.id.btnDecimal);
        btnCambiarSigno = findViewById(R.id.btnCambiarSigno);
        btnPorcentaje = findViewById(R.id.btnPorcentaje);

        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("0");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-0");
                } else {
                    etResultado.setText(texto + "0");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("1");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-1");
                } else {
                    etResultado.setText(texto + "1");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("2");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-2");
                } else {
                    etResultado.setText(texto + "2");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("3");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-3");
                } else {
                    etResultado.setText(texto + "3");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("4");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-4");
                } else {
                    etResultado.setText(texto + "4");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("5");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-5");
                } else {
                    etResultado.setText(texto + "5");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("6");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-6");
                } else {
                    etResultado.setText(texto + "6");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("7");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-7");
                } else {
                    etResultado.setText(texto + "7");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("8");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-8");
                } else {
                    etResultado.setText(texto + "8");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                String texto = etResultado.getText().toString();

                if (nuevoNumero || texto.equals("0")) {
                    etResultado.setText("9");
                    nuevoNumero = false;
                } else if (texto.equals("-0")) {
                    etResultado.setText("-9");
                } else {
                    etResultado.setText(texto + "9");
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btnSumar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (!operador.equals("") && !nuevoNumero) {
                    calcular();

                    if (etResultado.getText().toString().equals("Error")) {
                        return;
                    }
                }

                primerNumero = Double.parseDouble(
                        etResultado.getText().toString()
                );

                operador = "+";
                nuevoNumero = true;
                resultadoFinal = false;

                tvOperacion.setText(
                        formato.format(primerNumero) + " +"
                );
            }
        });

        btnRestar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (!operador.equals("") && !nuevoNumero) {
                    calcular();

                    if (etResultado.getText().toString().equals("Error")) {
                        return;
                    }
                }

                primerNumero = Double.parseDouble(
                        etResultado.getText().toString()
                );

                operador = "-";
                nuevoNumero = true;
                resultadoFinal = false;

                tvOperacion.setText(
                        formato.format(primerNumero) + " -"
                );
            }
        });

        btnMultiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (!operador.equals("") && !nuevoNumero) {
                    calcular();

                    if (etResultado.getText().toString().equals("Error")) {
                        return;
                    }
                }

                primerNumero = Double.parseDouble(
                        etResultado.getText().toString()
                );

                operador = "×";
                nuevoNumero = true;
                resultadoFinal = false;

                tvOperacion.setText(
                        formato.format(primerNumero) + " ×"
                );
            }
        });

        btnDividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (!operador.equals("") && !nuevoNumero) {
                    calcular();

                    if (etResultado.getText().toString().equals("Error")) {
                        return;
                    }
                }

                primerNumero = Double.parseDouble(
                        etResultado.getText().toString()
                );

                operador = "÷";
                nuevoNumero = true;
                resultadoFinal = false;

                tvOperacion.setText(
                        formato.format(primerNumero) + " ÷"
                );
            }
        });

        btnIgual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!operador.equals("") && !nuevoNumero) {
                    calcular();
                }
            }
        });

        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                primerNumero = 0;
                operador = "";
                nuevoNumero = true;
                resultadoFinal = false;

                etResultado.setText("0");
                tvOperacion.setText("");
            }
        });

        btnDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                if (nuevoNumero) {

                    etResultado.setText("0.");
                    nuevoNumero = false;

                } else {

                    String texto = etResultado.getText().toString();

                    if (!texto.contains(".")) {
                        etResultado.setText(texto + ".");
                    }
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btnCambiarSigno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                if (nuevoNumero && !operador.equals("")) {
                    etResultado.setText("-0");
                    nuevoNumero = false;

                } else {

                    String texto = etResultado.getText().toString();

                    if (texto.startsWith("-")) {
                        etResultado.setText(texto.substring(1));

                    } else {
                        etResultado.setText("-" + texto);
                    }

                    nuevoNumero = false;
                }

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });

        btnPorcentaje.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (etResultado.getText().toString().equals("Error")) {
                    return;
                }

                if (resultadoFinal) {
                    tvOperacion.setText("");
                    resultadoFinal = false;
                }

                if (nuevoNumero && !operador.equals("")) {
                    etResultado.setText("0");
                }

                double numero = Double.parseDouble(
                        etResultado.getText().toString()
                );

                double porcentaje = numero / 100;

                etResultado.setText(
                        formato.format(porcentaje)
                );

                nuevoNumero = false;

                if (!operador.equals("")) {
                    tvOperacion.setText(
                            formato.format(primerNumero) + " " +
                                    operador + " " +
                                    etResultado.getText().toString()
                    );
                }
            }
        });
    }

    private void calcular() {

        double segundoNumero = Double.parseDouble(
                etResultado.getText().toString()
        );

        double resultado = 0;

        if (operador.equals("+")) {

            resultado = primerNumero + segundoNumero;

        } else if (operador.equals("-")) {

            resultado = primerNumero - segundoNumero;

        } else if (operador.equals("×")) {

            resultado = primerNumero * segundoNumero;

        } else if (operador.equals("÷")) {

            if (segundoNumero == 0) {

                etResultado.setText("Error");
                tvOperacion.setText("No se puede dividir entre 0");

                primerNumero = 0;
                operador = "";
                nuevoNumero = true;
                resultadoFinal = true;

                return;
            }

            resultado = primerNumero / segundoNumero;
        }

        if (!Double.isFinite(resultado)) {

            etResultado.setText("Error");
            tvOperacion.setText("Operación no válida");

            primerNumero = 0;
            operador = "";
            nuevoNumero = true;
            resultadoFinal = true;

            return;
        }

        tvOperacion.setText(
                formato.format(primerNumero) + " " +
                        operador + " " +
                        formato.format(segundoNumero) + " ="
        );

        etResultado.setText(
                formato.format(resultado)
        );

        primerNumero = resultado;
        operador = "";
        nuevoNumero = true;
        resultadoFinal = true;
    }
}
