package Modelo;

import java.awt.event.KeyEvent;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Eventos {
    
    private static final int MIN_LENGTH = 8;
    private static final int MAX_LENGTH = 15;

    public void textKeyPress(KeyEvent evt) {
// declaramos una variable y le asignamos un evento
        char car = evt.getKeyChar();
        if ((car < 'a' || car > 'z') && (car < 'A' || car > 'Z')
                && (car != (char) KeyEvent.VK_BACK_SPACE) && (car != (char) KeyEvent.VK_SPACE)) {
            evt.consume();
        }
    }

    public void numberKeyPress(KeyEvent evt) {
// declaramos una variable y le asignamos un evento
        char car = evt.getKeyChar();
        if ((car < '0' || car > '9') && (car != (char) KeyEvent.VK_BACK_SPACE)) {
            evt.consume();
        }
    }

    public void numberDecimalKeyPress(KeyEvent evt, JTextField textField) {
// declaramos una variable y le asignamos un evento
        char car = evt.getKeyChar();
        if ((car < '0' || car > '9') && textField.getText().contains(".") && (car != (char) KeyEvent.VK_BACK_SPACE)) {
            evt.consume();
        } else if ((car < '0' || car > '9') && (car != '.') && (car != (char) KeyEvent.VK_BACK_SPACE)) {
            evt.consume();
        }
    }

    public void emailKeyPress(KeyEvent evt, JTextField textField) {
        char car = evt.getKeyChar();
        String text = textField.getText();
        int caretPosition = textField.getCaretPosition();

        // Crear la variable nuevo texto
        String newText;
        if (car == KeyEvent.VK_BACK_SPACE) {
            // Manejo del backspace
            return;
        } else {
            // Insertar el caracter en caretPosition
            newText = new StringBuilder(text).insert(caretPosition, car).toString();
        }

        // Permite caracteres especiales
        if (evt.isActionKey() || evt.isControlDown() || evt.isAltDown()) {
            return;
        }

        // Permite caracteres especiales de correo
        if (!Character.isLetterOrDigit(car) && car != '@' && car != '.'
                && car != '_' && car != '-' && car != '+') {
            evt.consume();
            return;
        }

        // Restringe el uso del arroba al principio
        if (car == '@' && caretPosition == 0) {
            evt.consume();
            return;
        }

        // Solo permite el uso de un arroba
        if (car == '@' && text.contains("@")) {
            evt.consume();
            return;
        }

        // Restringe el uso de múltiples puntos en la dirección de correo
        if (car == '.' && (caretPosition > 0 && text.charAt(caretPosition - 1) == '.')) {
            evt.consume();
            return;
        }

        // Restringe poner un punto despues de la arroba
        if (car == '.' && caretPosition > 0 && text.charAt(caretPosition - 1) == '@') {
            evt.consume();
            return;
        }

        // Restringe poner un punto al inicio del correo
        if (car == '.' && caretPosition == 0) {
            evt.consume();
            return;
        }
    }

    public boolean isValidEmail(String email) {
        // More comprehensive regex for email validation
        String emailRegex = "^[a-zA-Z0-9](?:[a-zA-Z0-9._-]*[a-zA-Z0-9])?@[a-zA-Z0-9](?:[a-zA-Z0-9.-]*[a-zA-Z0-9])?\\.[a-zA-Z]{2,}$";
        return Pattern.matches(emailRegex, email);
    }
    
    public void passwordKeyPress(KeyEvent evt, JPasswordField passwordField) {
        char car = evt.getKeyChar();
        
        // Allow backspace and control keys
        if (car == KeyEvent.VK_BACK_SPACE || evt.isActionKey() || 
            evt.isControlDown() || evt.isAltDown()) {
            return;
        }
        
        // Get current password
        String currentPassword = String.valueOf(passwordField.getPassword());
        
        // Check if adding this character exceeds max length
        if (currentPassword.length() >= MAX_LENGTH && car != KeyEvent.VK_BACK_SPACE) {
            evt.consume();
            return;
        }
        
        // Check for valid password characters
        if (!isValidPasswordChar(car)) {
            evt.consume();
            return;
        }
        
        // Check for three consecutive identical characters
        if (currentPassword.length() >= 2) {
            char lastChar = currentPassword.charAt(currentPassword.length() - 1);
            char secondLastChar = currentPassword.charAt(currentPassword.length() - 2);
            
            if (car == lastChar && car == secondLastChar) {
                evt.consume();
                return;
            }
        }
    }
    
    private boolean isValidPasswordChar(char c) {
        // Allow letters, numbers and special characters
        return Character.isLetterOrDigit(c) || 
               c == '@' || c == '#' || c == '$' || c == '%' || 
               c == '&' || c == '*' || c == '!' || c == '?' || 
               c == '-' || c == '_' || c == '+' || c == '=' || 
               c == '~' || c == '^' || c == '.' || c == ',';
    }
    
    public boolean validatePassword(JPasswordField passwordField) {
        String password = String.valueOf(passwordField.getPassword());
        
        // Check length
        if (password.length() < MIN_LENGTH) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña debe tener al menos " + MIN_LENGTH + " caracteres", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        if (password.length() > MAX_LENGTH) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña no puede exceder " + MAX_LENGTH + " caracteres", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        // Check for at least one uppercase letter
        if (!Pattern.compile("[A-Z]").matcher(password).find()) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña debe contener al menos una letra mayúscula", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        // Check for at least one lowercase letter
        if (!Pattern.compile("[a-z]").matcher(password).find()) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña debe contener al menos una letra minúscula", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        // Check for at least one digit
        if (!Pattern.compile("[0-9]").matcher(password).find()) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña debe contener al menos un número", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        // Check for at least one special character
        if (!Pattern.compile("[!@#$%&*?_\\-+=~^.,]").matcher(password).find()) {
            JOptionPane.showMessageDialog(null, 
                "La contraseña debe contener al menos un carácter especial", 
                "Contraseña inválida", 
                JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocus();
            return false;
        }
        
        // Check for three consecutive identical characters
        for (int i = 0; i < password.length() - 2; i++) {
            if (password.charAt(i) == password.charAt(i + 1) && 
                password.charAt(i) == password.charAt(i + 2)) {
                JOptionPane.showMessageDialog(null, 
                    "La contraseña no puede tener tres caracteres idénticos consecutivos", 
                    "Contraseña inválida", 
                    JOptionPane.WARNING_MESSAGE);
                passwordField.requestFocus();
                return false;
            }
        }
        return true;
    }
}
