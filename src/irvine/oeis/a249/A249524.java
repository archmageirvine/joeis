package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249524 Number of length n+5 0..2 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249524 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249524() {
    super(3, 6, Condition.MEAN, 1, false);
  }
}
