package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384825 G.f. A(x) satisfies -1/x^29 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+10).
 * @author Gregory Morse
 */
public class A384825 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384825() {
    super(1, 5, 0, 1);
  }
}
