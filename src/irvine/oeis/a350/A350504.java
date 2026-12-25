package irvine.oeis.a350;

import irvine.oeis.BinomialProductPeaks;

/**
 * A350504 Maximal coefficient of (1 + x) * (1 + x^3) * (1 + x^5) * ... * (1 + x^(2*n-1)).
 * @author Gregory Morse
 */
public class A350504 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A350504() {
    super(1, k -> 2 * k - 1, k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}
