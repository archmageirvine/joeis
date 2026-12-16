package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249192 Number of length n+6 0..3 arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249192 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249192() {
    super(4, 7, Condition.MEAN, 3, false);
  }
}
