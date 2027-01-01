package irvine.oeis.a381;

import irvine.oeis.a380.A380066;

/**
 * A381365 G.f. A(x) satisfies 1/3 = Sum_{n=-oo..+oo} x^n*A(x)^n * (A(x)^n + 2*x)^(2*n-1) * (x^n + 2*A(x))^(2*n-1).
 * @author Gregory Morse
 */
public class A381365 extends A380066 {

  /** Construct the sequence. */
  public A381365() {
    super(2, 2);
  }
}
