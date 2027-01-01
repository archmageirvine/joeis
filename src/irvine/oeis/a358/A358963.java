package irvine.oeis.a358;

/**
 * A358963 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (A(x) - x^(4*n+3))^(n-1).
 * @author Gregory Morse
 */
public class A358963 extends A358961 {

  /** Construct the sequence. */
  public A358963() {
    super(4);
  }
}
