package irvine.oeis.a369;

import irvine.oeis.PartialSumProductPeaks;

/**
 * A369774 Maximal coefficient of (1 - x) * (1 - x - x^2) * ... * (1 - x - x^2 - ... - x^n).
 * @author Gregory Morse
 */
public class A369774 extends PartialSumProductPeaks {

  /** Construct the sequence. */
  public A369774() {
    super(0, 1, k -> k, k -> -1);
  }
}
