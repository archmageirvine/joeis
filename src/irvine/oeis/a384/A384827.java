package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384827 G.f. A(x) satisfies -1/x^55 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+14).
 * @author Gregory Morse
 */
public class A384827 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384827() {
    super(1, 7, 0, 1);
  }
}
