package irvine.oeis.a380;

import irvine.oeis.BinomialProductPeaks;

/**
 * A380517 Absolute value of the minimum coefficient of (1 - x)^3 * (1 - x^2)^3 * (1 - x^3)^3 * ... * (1 - x^n)^3.
 * @author Gregory Morse
 */
public class A380517 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A380517() {
    super(1, k -> k, k -> -1, (k, n) -> 3,
      true, false, Statistic.NEGATIVE_EXTREME);
  }
}
