package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249525 Number of length n+5 0..3 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249525 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249525() {
    super(4, 6, Condition.MEAN, 1, false);
  }
}
