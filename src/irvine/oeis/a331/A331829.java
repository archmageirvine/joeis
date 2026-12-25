package irvine.oeis.a331;

import irvine.oeis.base.NegabinaryNivenSequence;

/**
 * A331829 Positive numbers k such that k and k + 1 are both positive negabinary-Niven numbers (A331728) and -k and -(k + 1) are both negative negabinary-Niven numbers (A331819).
 * @author Gregory Morse
 */
public class A331829 extends NegabinaryNivenSequence {

  /** Construct the sequence. */
  public A331829() {
    super(2, true, true);
  }
}
