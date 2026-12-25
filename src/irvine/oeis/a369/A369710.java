package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369710 Maximal coefficient of (1 - x)^2 * (1 - x^2)^2 * (1 - x^3)^2 * ... * (1 - x^n)^2.
 * @author Gregory Morse
 */
public class A369710 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369710() {
    super(1, k -> k, k -> -1, (k, n) -> 2,
      true, false, Statistic.MAX);
  }
}
