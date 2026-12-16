package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249207 Number of length n+6 0..3 arrays with no seven consecutive terms having five times the sum of any two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249207 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249207() {
    super(4, 7, Condition.MEAN, 2, false);
  }
}
