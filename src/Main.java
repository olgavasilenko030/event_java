import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
void main() {
   /* JFrame frame = new JFrame("Random Number Generator");
    JLabel label = new JLabel("Нажмите кнопку");
    JButton button = new JButton("Generate");

    button.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            Random random = new Random();
            int randomNumber = random.nextInt(100) + 1;

            label.setText("Число: " + randomNumber);
        }
    });

    frame.add(button);
    frame.add(label);

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(300, 200);
    frame.setLayout(new FlowLayout());
    frame.setVisible(true);*/
    // Создание окна
    JFrame frame = new JFrame("Проверка данных");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(350, 250);
    frame.setLayout(new GridLayout(5, 1, 5, 5));

    // Компоненты
    JTextField nameField = new JTextField();
    JTextField ageField = new JTextField();
    JButton submitButton = new JButton("Submit");
    JLabel resultLabel = new JLabel("Введите данные", SwingConstants.CENTER);

    // Добавление на форму
    frame.add(new JLabel("Имя:", SwingConstants.CENTER));
    frame.add(nameField);
    frame.add(new JLabel("Возраст:", SwingConstants.CENTER));
    frame.add(ageField);
    frame.add(submitButton);
    frame.add(resultLabel);

    // Логика обработки нажатия
    submitButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            String ageRaw = ageField.getText().trim();

            // Проверка имени
            if (name.isEmpty()) {
                resultLabel.setText("Ошибка: имя пустое");
                resultLabel.setForeground(Color.RED);
                return;
            }

            int age = -1;
            // Локальная обработка ошибки парсинга числа
            try {
                age = Integer.parseInt(ageRaw);
            } catch (NumberFormatException ex) {
                // Ошибка, если введен не текст вместо числа
            }

            // Проверка возраста
            if (age < 0) {
                resultLabel.setText("Ошибка: некорректный возраст");
                resultLabel.setForeground(Color.RED);
            } else {
                // Успешный результат
                resultLabel.setText("Пользователь: " + name + ", возраст: " + age);
                resultLabel.setForeground(new Color(0, 150, 0)); // Зеленый
            }
        }
    });

    // Отображение
    frame.setVisible(true);
}
