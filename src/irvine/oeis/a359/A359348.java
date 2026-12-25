package irvine.oeis.a359;

import irvine.oeis.BinomialProductPeaks;

/**
 * A359348 Maximal coefficient of (1 + x) * (1 + x^3) * (1 + x^6) * ... * (1 + x^(n*(n+1)/2)).
 * @author Gregory Morse
 */
public class A359348 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A359348() {
    super(1, k -> Math.toIntExact(k * (k + 1L) / 2), k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}
