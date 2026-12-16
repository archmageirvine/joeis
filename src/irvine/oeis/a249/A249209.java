package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249209 Number of length n+6 0..5 arrays with no seven consecutive terms having five times the sum of any two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249209 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249209() {
    super(6, 7, Condition.MEAN, 2, false);
  }
}
