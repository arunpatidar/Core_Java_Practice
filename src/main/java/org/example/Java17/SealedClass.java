package org.example.Java17;

public class SealedClass {
    public static void main(String[] args) {

    }
    sealed class Shape permits Square,Circle, Rectangle, WeirdShape/*, Triangle*/ { }

    public non-sealed class Circle extends Shape { }
    public final class Square extends Shape { }

    public sealed class Rectangle extends Shape permits TransparentRectangle, FilledRectangle { }
    public final class TransparentRectangle extends Rectangle { }
    public final class FilledRectangle extends Rectangle { }

    public non-sealed class WeirdShape extends Shape { }

    /*class AnotherClass1 extends Circle{};*/ //Compile Time Error (Cannot inherit from final 'Java17.org.example.InterviewProgramXoriant.SealedClass.Circle')
    /*class AnotherClass2 extends Rectangle{};*/ //Compile Time Error ('AnotherClass2' is not allowed in the sealed hierarchy)
    class AnotherClass3 extends WeirdShape{};
    public final class Triangle {}; //Compile Time Error (Invalid permits clause: 'Triangle' must directly extend 'Shape')

}
