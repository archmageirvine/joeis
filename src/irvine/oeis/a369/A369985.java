package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369985 Maximum of the absolute value of the coefficients of (1 - x) * (1 - x^3) * (1 - x^6) * ... * (1 - x^(n*(n+1)/2)).
 * @author Gregory Morse
 */
public class A369985 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369985() {
    super(1, k -> Math.toIntExact(k * (k + 1L) / 2), k -> -1, (k, n) -> 1,
      true, false, Statistic.ABSOLUTE_MAX);
  }
}
