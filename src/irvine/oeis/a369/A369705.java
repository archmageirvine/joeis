package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369705 Maximal coefficient of (1 + x) * (1 - x^2) * (1 + x^3) * ... * (1 - (-x)^n).
 * @author Gregory Morse
 */
public class A369705 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369705() {
    super(1, k -> k, k -> (k & 1) == 1 ? 1 : -1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}
