package irvine.oeis.a369;

import irvine.oeis.BinomialProductPeaks;

/**
 * A369706 Maximal coefficient of (1 + x^2) * (1 + x^3) * (1 + x^4) * ... * (1 + x^n).
 * @author Gregory Morse
 */
public class A369706 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A369706() {
    super(2, k -> k, k -> 1, (k, n) -> 1,
      true, false, Statistic.MAX);
  }
}
