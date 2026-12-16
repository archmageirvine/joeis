package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249211 Number of length n+6 0..7 arrays with no seven consecutive terms having five times the sum of any two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249211 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249211() {
    super(8, 7, Condition.MEAN, 2, false);
  }
}
