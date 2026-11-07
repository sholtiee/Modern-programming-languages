package Practice4;

import java.util.Objects;

/*
 * Взята программа Lab2Menu из ЛР3 (энергия покоя E = m * c^2).
 * Предметная область: энергия тела массы m.
 * Body - тело, считает энергию покоя E = m * c^2.
 * MovingBody - движущееся тело со скоростью v, кинетическая энергия E = m * v^2 / 2.
 * LiftedBody - тело на высоте h, потенциальная энергия E = m * g * h.
 * Масса в кг, скорость в м/с, высота в м, энергия в Дж.
 *
 * Инкапсуляция: поля private, доступ через геттеры, значения проверяются в конструкторе.
 * Наследование: MovingBody и LiftedBody наследуют от Body массу и общие методы.
 * Переопределение: в наследниках заново написаны getEnergy(), toString(), equals(), hashCode().
 * Полиморфизм: в массиве Body лежат разные объекты, и getEnergy() вызывается у каждого свой.
 */
public class Task3 {

    public static void main(String[] args) {
        Body body = new MovingBody(2, 15);
        System.out.println("Переменная типа Body: " + body);
        System.out.printf("E = %.2f Дж%n", body.getEnergy());
        System.out.println();

        Body[] bodies = {
                new Body(0.5),
                body,
                new MovingBody(1200, 20),
                new LiftedBody(10, 30)
        };
        for (int i = 0; i < bodies.length; i++) {
            System.out.println(bodies[i]);
            System.out.printf("E = %.2f Дж%n", bodies[i].getEnergy());
        }
        System.out.println();

        Body m1 = new MovingBody(2, 15);
        Body m2 = new MovingBody(2, 20);
        Body l1 = new LiftedBody(2, 15);
        System.out.println("body.equals(m1): " + body.equals(m1));
        System.out.println("body.equals(m2): " + body.equals(m2));
        System.out.println("body.equals(l1): " + body.equals(l1));
        System.out.println("hashCode body = " + body.hashCode() + ", m1 = " + m1.hashCode());
        System.out.println();

        try {
            Body bad = new LiftedBody(5, -3);
            System.out.println(bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

class Body {

    static final double C = 299_792_458;

    private double mass;

    public Body(double mass) {
        if (mass < 0 || Double.isNaN(mass) || Double.isInfinite(mass)) {
            throw new IllegalArgumentException("Масса должна быть неотрицательным числом");
        }
        this.mass = mass;
    }

    public double getMass() {
        return mass;
    }

    // энергия покоя
    public double getEnergy() {
        return mass * C * C;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{m=" + mass + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Body body = (Body) o;
        return Double.compare(body.mass, mass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(mass);
    }
}

class MovingBody extends Body {

    private double speed;

    public MovingBody(double mass, double speed) {
        super(mass);
        // формула m * v^2 / 2 годится только для скоростей много меньше скорости света
        if (speed < 0 || speed >= C) {
            throw new IllegalArgumentException("Скорость должна быть от 0 до скорости света");
        }
        this.speed = speed;
    }

    public double getSpeed() {
        return speed;
    }

    @Override
    public double getEnergy() {
        return getMass() * speed * speed / 2;
    }

    @Override
    public String toString() {
        return "MovingBody{m=" + getMass() + ", v=" + speed + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        MovingBody that = (MovingBody) o;
        return Double.compare(that.speed, speed) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMass(), speed);
    }
}

class LiftedBody extends Body {

    static final double G = 9.81;

    private double height;

    public LiftedBody(double mass, double height) {
        super(mass);
        if (height < 0) {
            throw new IllegalArgumentException("Высота не может быть отрицательной");
        }
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getEnergy() {
        return getMass() * G * height;
    }

    @Override
    public String toString() {
        return "LiftedBody{m=" + getMass() + ", h=" + height + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        LiftedBody that = (LiftedBody) o;
        return Double.compare(that.height, height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMass(), height);
    }
}
