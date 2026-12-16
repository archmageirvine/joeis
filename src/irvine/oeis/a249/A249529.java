package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249529 Number of length n+5 0..7 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249529 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249529() {
    super(8, 6, Condition.MEAN, 1, false);
  }
}
