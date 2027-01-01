package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369983 Maximum of the absolute value of the coefficients of (1 - x)^3 * (1 - x^2)^3 * (1 - x^3)^3 * ... * (1 - x^n)^3.
 * @author Gregory Morse
 */
public class A369983 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369983() {
    super(1, k -> k, k -> -1, (k, n) -> 3,
      true, false, Statistic.ABSOLUTE_MAX);
  }
}
