package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384826 G.f. A(x) satisfies 1/x^41 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+12).
 * @author Gregory Morse
 */
public class A384826 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384826() {
    super(1, 6, 0, 1);
  }
}
