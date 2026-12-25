package irvine.oeis.a378;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A378571 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^(2*n) * (A(x)^n + 1)^(2*n+1).
 * @author Gregory Morse
 */
public class A378571 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A378571() {
    super(2, 1, 0, 1, 2, 1);
  }
}
