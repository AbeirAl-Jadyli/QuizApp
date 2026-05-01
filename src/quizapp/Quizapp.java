package quizapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Quizapp {

    JFrame loginFrame, quizFrame, resultFrame;
    JTextField username;
    JPasswordField password;

    JLabel question, timerLabel;
    JRadioButton op1, op2, op3, op4;
    ButtonGroup bg;
    JButton next;

    int score = 0;
    int q = 0;
    int timeLeft = 2400;

    Color bgColor = new Color(24, 26, 32);
    Color cardColor = new Color(35, 38, 47);
    Color accent = new Color(0, 173, 181);
    Color textColor = Color.WHITE;

    String[][] questions = {
        {"ما المقصود بالاختبارات الإلكترونية؟","اختبارات ورقية","تقييم بالتكنولوجيا","اختبار شفهي","لا شيء","2"},
        {"من مزايا الاختبارات الإلكترونية؟","بطء","دقة ومرونة","تعقيد","زيادة الوقت","2"},
        {"Java تستخدم في؟","الرسم","البرمجة","الطباعة","الألعاب فقط","2"},
        {"من مكونات الاختبار؟","الأسئلة","الأقلام","الورق","الكتب","1"},
        {"التصحيح يتم؟","يدوي","تلقائي","عشوائي","بطيء","2"},
        {"نوع من الأسئلة؟","اختيار متعدد","رسم","صوت","فيديو","1"},
        {"التغذية الراجعة؟","عرض النتائج","حذف","طباعة","إلغاء","1"},
        {"التقارير تستخدم؟","تحليل الأداء","حذف","إلغاء","طباعة","1"},
        {"تحدي من التحديات؟","الغش","السرعة","الدقة","سهولة","1"},
        {"تحتاج الاختبارات؟","إنترنت","ورق","قلم","كتاب","1"},
        {"نوع اختبار؟","تكويني","صوتي","يدوي","قديم","1"},
        {"اختبار تكيفي؟","حسب المستوى","حسب الوقت","عشوائي","ثابت","1"},
        {"نظام LMS؟","Moodle","Word","Paint","Excel","1"},
        {"Google Forms؟","اختبارات","رسم","ألعاب","كتابة","1"},
        {"Kahoot؟","ألعاب","ورق","كتابة","صوت","1"},
        {"خطوة تصميم؟","تحليل","حذف","رسم","طباعة","1"},
        {"الأهداف تكون؟","واضحة","غامضة","صعبة","عشوائية","1"},
        {"خاصية الأهداف؟","قابلة للقياس","غير مهمة","غير واضحة","صعبة","1"},
        {"نوع سؤال؟","صح وخطأ","صوت","فيديو","رسم","1"},
        {"المقالية تقيس؟","الفهم","الحفظ","السرعة","التكرار","1"},
        {"Java هي؟","لغة برمجة","جهاز","برنامج","نظام","1"},
        {"ميزة Java؟","منصات متعددة","بطء","تعقيد","ضعف","1"},
        {"JVM؟","آلة جافا الافتراضية","نظام","برنامج","محرر","1"},
        {"Java تدعم؟","OOP","صوت","فيديو","رسم","1"},
        {"OOP؟","برمجة كائنية","برنامج","موقع","جهاز","1"},
        {"Java تعمل؟","كل الأنظمة","Windows فقط","Linux فقط","Android فقط","1"},
        {"Bytecode؟","كود وسيط","نهائي","صوت","فيديو","1"},
        {"JDK؟","تطوير","تشغيل","حذف","رسم","1"},
        {"Java تستخدم؟","اختبارات","رسم","طباعة","كتابة","1"},
        {"Java آمنة؟","نعم","لا","قليلاً","ضعيفة","1"},
        {"ميزة؟","نتائج فورية","بطء","تعقيد","صعوبة","1"},
        {"Kahoot؟","تفاعلي","ورقي","يدوي","ثابت","1"},
        {"أداة Java؟","NetBeans","Paint","Word","Excel","1"},
        {"Java من؟","Sun Microsystems","Google","Apple","Microsoft","1"},
        {"ظهرت؟","1995","2000","2010","1980","1"},
        {"Java تستخدم؟","كل ما سبق","رسم","صوت","فيديو","1"},
        {"Java؟","متعددة","ضعيفة","محدودة","قديمة","1"},
        {"أنواع؟","Applet و Application","Applet","Application","لا شيء","1"},
        {"تستخدم في؟","كل ما سبق","ويب","هاتف","سطح مكتب","1"},
        {"Java لغة؟","آمنة","ضعيفة","بطيئة","قديمة","1"}
    };

    public Quizapp() {
        showLogin();
    }

    void styleButton(JButton btn) {
        btn.setBackground(accent);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
    }

    void styleRadio(JRadioButton r) {
        r.setBackground(cardColor);
        r.setForeground(textColor);
    }

    void showLogin() {
        loginFrame = new JFrame("Login");
        loginFrame.getContentPane().setBackground(bgColor);

        username = new JTextField();
        password = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        styleButton(loginBtn);

        JLabel userLabel = new JLabel("Username", JLabel.CENTER);
        userLabel.setForeground(textColor);

        JLabel passLabel = new JLabel("Password", JLabel.CENTER);
        passLabel.setForeground(textColor);

        // ⭐ التعديل المهم هنا
        username.setBackground(cardColor);
        username.setForeground(Color.WHITE);
        username.setCaretColor(Color.WHITE);

        password.setBackground(cardColor);
        password.setForeground(Color.WHITE);
        password.setCaretColor(Color.WHITE);

        loginFrame.setLayout(new GridLayout(5,1,10,10));

        loginFrame.add(userLabel);
        loginFrame.add(username);
        loginFrame.add(passLabel);
        loginFrame.add(password);
        loginFrame.add(loginBtn);

        loginFrame.setSize(300,300);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);

        loginBtn.addActionListener(e -> {
            if(username.getText().equals("abeir") && new String(password.getPassword()).equals("1234")) {
                loginFrame.dispose();
                startQuiz();
            } else {
                JOptionPane.showMessageDialog(loginFrame,"Wrong login!");
            }
        });
    }

    void startQuiz() {
        quizFrame = new JFrame("Quiz");
        quizFrame.getContentPane().setBackground(bgColor);
        quizFrame.setLayout(null);

        timerLabel = new JLabel("Time: 40:00");
        timerLabel.setForeground(accent);

        question = new JLabel();
        question.setForeground(textColor);

        op1 = new JRadioButton();
        op2 = new JRadioButton();
        op3 = new JRadioButton();
        op4 = new JRadioButton();

        styleRadio(op1);
        styleRadio(op2);
        styleRadio(op3);
        styleRadio(op4);

        bg = new ButtonGroup();
        bg.add(op1); bg.add(op2); bg.add(op3); bg.add(op4);

        next = new JButton("Next");
        styleButton(next);

        timerLabel.setBounds(350,10,120,30);
        question.setBounds(50,50,400,30);
        op1.setBounds(50,100,300,30);
        op2.setBounds(50,140,300,30);
        op3.setBounds(50,180,300,30);
        op4.setBounds(50,220,300,30);
        next.setBounds(150,270,120,35);

        quizFrame.add(timerLabel);
        quizFrame.add(question);
        quizFrame.add(op1);
        quizFrame.add(op2);
        quizFrame.add(op3);
        quizFrame.add(op4);
        quizFrame.add(next);

        quizFrame.setSize(500,400);
        quizFrame.setLocationRelativeTo(null);
        quizFrame.setVisible(true);

        loadQuestion();

        Timer timer = new Timer(1000, e -> {
            timeLeft--;
            int minutes = timeLeft / 60;
            int seconds = timeLeft % 60;
            timerLabel.setText("Time: " + minutes + ":" + (seconds < 10 ? "0" : "") + seconds);

            if(timeLeft <= 0){
                ((Timer)e.getSource()).stop();
                showResult();
            }
        });
        timer.start();

        next.addActionListener(e -> {
            checkAnswer();
            q++;
            if(q < questions.length){
                loadQuestion();
            } else {
                showResult();
            }
        });
    }

    void loadQuestion() {
        bg.clearSelection();
        question.setText((q+1)+"- "+questions[q][0]);
        op1.setText(questions[q][1]);
        op2.setText(questions[q][2]);
        op3.setText(questions[q][3]);
        op4.setText(questions[q][4]);
    }

    void checkAnswer() {
        int correct = Integer.parseInt(questions[q][5]);

        if(correct == 1 && op1.isSelected()) score++;
        if(correct == 2 && op2.isSelected()) score++;
        if(correct == 3 && op3.isSelected()) score++;
        if(correct == 4 && op4.isSelected()) score++;
    }

    void showResult() {
        quizFrame.dispose();

        resultFrame = new JFrame("Result");
        resultFrame.getContentPane().setBackground(bgColor);

        JLabel result = new JLabel("Your Score: " + score + " / 40", JLabel.CENTER);
        result.setForeground(accent);
        result.setFont(new Font("Arial", Font.BOLD, 22));

        resultFrame.add(result);
        resultFrame.setSize(400,200);
        resultFrame.setLocationRelativeTo(null);
        resultFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new Quizapp();
    }
}