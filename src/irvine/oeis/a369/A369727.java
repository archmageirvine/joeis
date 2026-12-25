package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369727 Maximal coefficient of ( (1 - x) * (1 - x^2) * (1 - x^3) * ... * (1 - x^n) )^n.
 * @author Gregory Morse
 */
public class A369727 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369727() {
    super(1, k -> k, k -> -1, (k, n) -> n,
      true, true, Statistic.MAX);
  }
}
