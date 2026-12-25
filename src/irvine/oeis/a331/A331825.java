package irvine.oeis.a331;

import irvine.oeis.base.NegabinaryNivenSequence;

/**
 * A331825 Positive numbers k such that -k, -(k + 1), -(k + 2), and -(k + 3) are 4 consecutive negative negabinary-Niven numbers (A331728).
 * @author Gregory Morse
 */
public class A331825 extends NegabinaryNivenSequence {

  /** Construct the sequence. */
  public A331825() {
    super(4, false, true);
  }
}
