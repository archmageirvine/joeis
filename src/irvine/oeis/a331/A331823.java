package irvine.oeis.a331;

import irvine.oeis.base.NegabinaryNivenSequence;

/**
 * A331823 Positive numbers k such that -k, -(k + 1), and -(k + 2) are 3 consecutive negative negabinary-Niven numbers (A331728).
 * @author Gregory Morse
 */
public class A331823 extends NegabinaryNivenSequence {

  /** Construct the sequence. */
  public A331823() {
    super(3, false, true);
  }
}
