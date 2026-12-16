package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249288 Number of length n+3 0..6 arrays with no four consecutive terms having the sum of any three elements equal to three times the fourth.
 * @author Gregory Morse
 */
public class A249288 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249288() {
    super(7, 4, Condition.MEAN, 1, false);
  }
}
