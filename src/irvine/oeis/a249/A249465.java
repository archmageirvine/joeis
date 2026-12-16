package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249465 Number of length n+4 0..7 arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249465 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249465() {
    super(8, 5, Condition.MEAN, 1, false);
  }
}
