package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249463 Number of length n+4 0..5 arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249463 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249463() {
    super(6, 5, Condition.MEAN, 1, false);
  }
}
