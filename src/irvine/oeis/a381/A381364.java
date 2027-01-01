package irvine.oeis.a381;

import irvine.oeis.a380.A380066;

/**
 * A381364 G.f. A(x) satisfies 1/3 = Sum_{n=-oo..+oo} x^n*A(x)^n * (A(x)^n + 2*x)^(n-1) * (x^n + 2*A(x))^(n-1).
 * @author Gregory Morse
 */
public class A381364 extends A380066 {

  /** Construct the sequence. */
  public A381364() {
    super(1, 2);
  }
}
