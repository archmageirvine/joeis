package irvine.oeis.a381;

import irvine.oeis.a380.A380066;

/**
 * A381363 G.f. A(x) satisfies 1/2 = Sum_{n=-oo..+oo} x^n*A(x)^n * (A(x)^n + x)^(3*n-1) * (x^n + A(x))^(3*n-1).
 * @author Gregory Morse
 */
public class A381363 extends A380066 {

  /** Construct the sequence. */
  public A381363() {
    super(3, 1);
  }
}
