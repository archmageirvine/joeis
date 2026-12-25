package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369725 Maximal coefficient of ( (1 + x) * (1 + x^2) * (1 + x^3) * ... * (1 + x^n) )^n.
 * @author Gregory Morse
 */
public class A369725 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369725() {
    super(1, k -> k, k -> 1, (k, n) -> n,
      true, true, Statistic.MAX);
  }
}
