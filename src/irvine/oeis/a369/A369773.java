package irvine.oeis.a369;

import irvine.oeis.PartialSumProductPeaks;

/**
 * A369773 Maximal coefficient of (1 + x) * (1 + x - x^2) * ... * (1 + x - x^2 + ... - (-x)^n).
 * @author Gregory Morse
 */
public class A369773 extends PartialSumProductPeaks {

  /** Construct the sequence. */
  public A369773() {
    super(0, 1, k -> k, k -> (k & 1) == 0 ? -1 : 1);
  }
}
