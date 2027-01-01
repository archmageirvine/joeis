package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369986 Maximum of the absolute value of the coefficients of (1 - x) * (1 - x^4) * (1 - x^9) * ... * (1 - x^(n^2)).
 * @author Gregory Morse
 */
public class A369986 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369986() {
    super(1, k -> Math.multiplyExact(k, k), k -> -1, (k, n) -> 1,
      true, false, Statistic.ABSOLUTE_MAX);
  }
}
