package irvine.oeis.a350;

import irvine.oeis.BinomialProductPeaks;

/**
 * A350394 Largest degree of x with the largest coefficient in Product_{k=1..n} (1 + x^k).
 * @author Gregory Morse
 */
public class A350394 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A350394() {
    super(1, k -> k, k -> 1, (k, n) -> 1,
      true, false, Statistic.LAST);
  }
}
