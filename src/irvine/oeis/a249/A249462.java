package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249462 Number of length n+4 0..4 arrays with no five consecutive terms having four times any element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249462 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249462() {
    super(5, 5, Condition.MEAN, 1, false);
  }
}
