package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369987 Maximum of the absolute value of the coefficients of (1 - x) * (1 - x^8) * (1 - x^27) * ... * (1 - x^(n^3)).
 * @author Gregory Morse
 */
public class A369987 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369987() {
    super(1, k -> Math.toIntExact((long) k * k * k), k -> -1, (k, n) -> 1,
      true, false, Statistic.ABSOLUTE_MAX);
  }
}
