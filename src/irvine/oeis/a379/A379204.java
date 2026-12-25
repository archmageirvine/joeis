package irvine.oeis.a379;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A379204 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (A(x)^n + 4)^(n+1).
 * @author Gregory Morse
 */
public class A379204 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A379204() {
    super(1, 1, 0, 4, 1, 1);
  }
}
