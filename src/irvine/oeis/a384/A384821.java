package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384821 G.f. A(x) satisfies -1/x = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+2).
 * @author Gregory Morse
 */
public class A384821 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384821() {
    super(1, 1, 0, 1);
  }
}
