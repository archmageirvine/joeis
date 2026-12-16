package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249461 Number of length n+4 0..3 arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249461 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249461() {
    super(4, 5, Condition.MEAN, 1, false);
  }
}
