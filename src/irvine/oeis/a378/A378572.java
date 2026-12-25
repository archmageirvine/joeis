package irvine.oeis.a378;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A378572 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^(2*n) * (A(x)^n + 2)^(2*n+1).
 * @author Gregory Morse
 */
public class A378572 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A378572() {
    super(2, 1, 0, 2, 2, 1);
  }
}
