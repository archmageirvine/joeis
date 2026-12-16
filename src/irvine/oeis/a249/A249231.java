package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249231 Number of length n+5 0..6 arrays with no six consecutive terms having two times the sum of any two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249231 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249231() {
    super(7, 6, Condition.MEAN, 2, false);
  }
}
