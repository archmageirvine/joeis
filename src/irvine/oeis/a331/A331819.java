package irvine.oeis.a331;

import irvine.oeis.base.NegabinaryNivenSequence;

/**
 * A331819 Positive numbers k such that -k is a negative negabinary-Niven number, i.e., divisible by the sum of digits of its negabinary representation (A027615).
 * @author Gregory Morse
 */
public class A331819 extends NegabinaryNivenSequence {

  /** Construct the sequence. */
  public A331819() {
    super(1, false, true);
  }
}
