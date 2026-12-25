package irvine.oeis.a331;

import irvine.oeis.base.NegabinaryNivenSequence;

/**
 * A331821 Positive numbers k such that -k and -(k + 1) are both negabinary-Niven numbers (A331728).
 * @author Gregory Morse
 */
public class A331821 extends NegabinaryNivenSequence {

  /** Construct the sequence. */
  public A331821() {
    super(2, false, true);
  }
}
