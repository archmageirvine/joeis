package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369764 Maximal coefficient of (1 - x) * (1 - x^8) * (1 - x^27) * ... * (1 - x^(n^3)).
 * @author Gregory Morse
 */
public class A369764 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369764() {
    super(1, k -> Math.multiplyExact(Math.multiplyExact(k, k), k), k -> -1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}
