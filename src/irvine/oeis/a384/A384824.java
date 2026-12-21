package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384824 G.f. A(x) satisfies 1/x^19 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+8).
 * @author Gregory Morse
 */
public class A384824 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384824() {
    super(1, 4, 0, 1);
  }
}
