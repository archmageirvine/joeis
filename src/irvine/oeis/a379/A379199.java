package irvine.oeis.a379;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A379199 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (A(x)^n - 1)^(n+1).
 * @author Gregory Morse
 */
public class A379199 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A379199() {
    super(1, 1, 0, -1, 1, 1);
  }
}
