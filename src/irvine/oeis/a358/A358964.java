package irvine.oeis.a358;

/**
 * A358964 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (A(x) - x^(5*n+4))^(n-1).
 * @author Gregory Morse
 */
public class A358964 extends A358961 {

  /** Construct the sequence. */
  public A358964() {
    super(5);
  }
}
