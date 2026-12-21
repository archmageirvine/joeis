package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384822 G.f. A(x) satisfies 1/x^5 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+4).
 * @author Gregory Morse
 */
public class A384822 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384822() {
    super(1, 2, 0, 1);
  }
}
