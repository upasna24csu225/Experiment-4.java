import java.util.Scanner;

class Complex {
    int real, imag;

    Complex(int r, int i) {
        real = r;
        imag = i;
    }

    Complex add(Complex c) {
        return new Complex(real + c.real, imag + c.imag);
    }

    Complex subtract(Complex c) {
        return new Complex(real - c.real, imag - c.imag);
    }

    Complex multiply(Complex c) {
        int r = real * c.real - imag * c.imag;
        int i = real * c.imag + imag * c.real;
        return new Complex(r, i);
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    public static void main(String[] args) {
        System.out.println("Upasna 24csu225");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real part of first number: ");
        int r1 = sc.nextInt();
        System.out.print("Enter imaginary part of first number: ");
        int i1 = sc.nextInt();
        Complex c1 = new Complex(r1, i1);

        System.out.print("Enter real part of second number: ");
        int r2 = sc.nextInt();
        System.out.print("Enter imaginary part of second number: ");
        int i2 = sc.nextInt();
        Complex c2 = new Complex(r2, i2);

        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex prod = c1.multiply(c2);

        System.out.print("Sum: "); sum.display();
        System.out.print("Difference: "); diff.display();
        System.out.print("Product: "); prod.display();

        sc.close();
    }
}
