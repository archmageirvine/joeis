package irvine.oeis.a379;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A379205 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (A(x)^n + 5)^(n+1).
 * @author Gregory Morse
 */
public class A379205 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A379205() {
    super(1, 1, 0, 5, 1, 1);
  }
}
