package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249528 Number of length n+5 0..6 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249528 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249528() {
    super(7, 6, Condition.MEAN, 1, false);
  }
}
