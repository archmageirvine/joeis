package irvine.oeis.a358;

/**
 * A358962 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (A(x) - x^(3*n+2))^(n-1).
 * @author Gregory Morse
 */
public class A358962 extends A358961 {

  /** Construct the sequence. */
  public A358962() {
    super(3);
  }
}
