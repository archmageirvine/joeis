package irvine.oeis.a357;

/**
 * A357796 a(n) = coefficient of x^n in the power series A(x) such that: 1 = Sum_{n=-oo..+oo} n*(n+1)*(n+2)*(n+3)/4! * x^n * (1 - x^(n+3))^n * A(x)^(n+3).
 * @author Gregory Morse
 */
public class A357796 extends A357158 {

  /** Construct the sequence. */
  public A357796() {
    super(3);
  }
}
