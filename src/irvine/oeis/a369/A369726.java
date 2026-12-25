package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369726 Maximal coefficient of (1 - x) * (1 - x^2)^2 * (1 - x^3)^3 * ... * (1 - x^n)^n.
 * @author Gregory Morse
 */
public class A369726 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369726() {
    super(1, k -> k, k -> -1, (k, n) -> k,
      true, false, Statistic.MAX);
  }
}
