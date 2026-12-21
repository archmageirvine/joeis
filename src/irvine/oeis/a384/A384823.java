package irvine.oeis.a384;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A384823 G.f. A(x) satisfies -1/x^11 = Sum_{n=-oo..+oo} A(x)^n * x^n * (1 - x^n)^(n+6).
 * @author Gregory Morse
 */
public class A384823 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A384823() {
    super(1, 3, 0, 1);
  }
}
