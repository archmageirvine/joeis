package irvine.oeis.a359;

import irvine.oeis.BinomialProductPeaks;

/**
 * A359389 Maximal coefficient of Product_{k=1..n} (1 + 2*x^k).
 * @author Gregory Morse
 */
public class A359389 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A359389() {
    super(1, k -> k, k -> 2, (k, n) -> 1,
      false, false, Statistic.MAX);
  }
}
