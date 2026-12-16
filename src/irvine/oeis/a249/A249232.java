package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249232 Number of length n+5 0..7 arrays with no six consecutive terms having two times the sum of any two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249232 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249232() {
    super(8, 6, Condition.MEAN, 2, false);
  }
}
