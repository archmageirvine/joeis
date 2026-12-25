package irvine.oeis.a378;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A378264 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (1 + A(x)^n)^(n+1).
 * @author Gregory Morse
 */
public class A378264 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A378264() {
    super(1, 1, 0, 1, 1, 1);
  }
}
