package irvine.oeis.a379;

import irvine.oeis.gf.BilateralReversionSequence;

/**
 * A379203 G.f. A(x) satisfies 1/x = Sum_{n=-oo..+oo} A(x)^n * (A(x)^n + 3)^(n+1).
 * @author Gregory Morse
 */
public class A379203 extends BilateralReversionSequence {

  /** Construct the sequence. */
  public A379203() {
    super(1, 1, 0, 3, 1, 1);
  }
}
