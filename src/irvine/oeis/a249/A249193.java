package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249193 Number of length n+6 0..4 arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249193 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249193() {
    super(5, 7, Condition.MEAN, 3, false);
  }
}
