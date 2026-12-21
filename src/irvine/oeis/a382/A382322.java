package irvine.oeis.a382;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A382322 G.f. A(x) satisfies -2 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n+1) * (1 + x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A382322 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A382322() {
    super(2, 1, 0, -2);
  }
}
