package irvine.oeis.a378;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A378574 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^(3*n) * (A(x)^n - 1)^(2*n).
 * @author Gregory Morse
 */
public class A378574 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A378574() {
    super(3, 1, 0, -1, 2, 0);
  }
}
