package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249464 Number of length n+4 0..6 arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249464 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249464() {
    super(7, 5, Condition.MEAN, 1, false);
  }
}
