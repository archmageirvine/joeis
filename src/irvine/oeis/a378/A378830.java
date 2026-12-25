package irvine.oeis.a378;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A378830 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (1 + A(x)^(2*n+1))^(n+1).
 * @author Gregory Morse
 */
public class A378830 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A378830() {
    super(1, 2, 1, 1, 1, 1);
  }
}
