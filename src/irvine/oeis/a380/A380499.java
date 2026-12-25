package irvine.oeis.a380;

import irvine.oeis.BinomialProductPeaks;

/**
 * A380499 Absolute value of the minimum coefficient of (1 - x)^2 * (1 - x^2)^2 * (1 - x^3)^2 * ... * (1 - x^n)^2.
 * @author Gregory Morse
 */
public class A380499 extends BinomialProductPeaks {

  /** Construct the sequence. */
  public A380499() {
    super(1, k -> k, k -> -1, (k, n) -> 2,
      true, false, Statistic.NEGATIVE_EXTREME);
  }
}
