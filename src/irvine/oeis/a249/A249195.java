package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249195 Number of length n+6 0..6 arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249195 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249195() {
    super(7, 7, Condition.MEAN, 3, false);
  }
}
