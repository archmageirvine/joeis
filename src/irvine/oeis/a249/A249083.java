package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249083 Number of length n+5 0..6 arrays with every six consecutive terms having two times the sum of some two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249083 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249083() {
    super(7, 6, Condition.MEAN, 2, true);
  }
}
