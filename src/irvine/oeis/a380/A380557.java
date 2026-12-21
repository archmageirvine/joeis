package irvine.oeis.a380;

import irvine.oeis.gf.BilateralLaurentSeries;

/**
 * A380557 G.f. satisfies A(x) such that: -1 = Sum_{n=-oo..+oo} (-1)^n * x^(2*n+1) * (1 + x^n)^(n+1) * A(x)^n.
 * @author Gregory Morse
 */
public class A380557 extends BilateralLaurentSeries {

  /** Construct the sequence. */
  public A380557() {
    super(2, 1, 0, -1);
  }
}
