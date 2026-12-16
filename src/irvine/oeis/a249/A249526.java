package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249526 Number of length n+5 0..4 arrays with no six consecutive terms having five times any element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249526 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249526() {
    super(5, 6, Condition.MEAN, 1, false);
  }
}
