package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249084 Number of length n+5 0..7 arrays with every six consecutive terms having two times the sum of some two elements equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249084 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249084() {
    super(8, 6, Condition.MEAN, 2, true);
  }
}
