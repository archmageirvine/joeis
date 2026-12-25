package irvine.oeis.a379;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A379202 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (A(x)^n + 2)^(n+1).
 * @author Gregory Morse
 */
public class A379202 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A379202() {
    super(1, 1, 0, 2, 1, 1);
  }
}
