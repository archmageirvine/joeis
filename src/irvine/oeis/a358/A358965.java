package irvine.oeis.a358;

/**
 * A358965 a(n) = coefficient of x^n in A(x) such that: 1 = Sum_{n=-oo..+oo} x^n * (A(x) - x^(6*n+5))^(n-1).
 * @author Gregory Morse
 */
public class A358965 extends A358961 {

  /** Construct the sequence. */
  public A358965() {
    super(6);
  }
}
