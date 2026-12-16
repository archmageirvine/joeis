package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249527 Number of length n+5 0..5 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249527 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249527() {
    super(6, 6, Condition.MEAN, 1, false);
  }
}
