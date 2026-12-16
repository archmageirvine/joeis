package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249496 Number of length n+5 0..7 arrays with every six consecutive terms having five times some element equal to the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249496 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249496() {
    super(8, 6, Condition.MEAN, 1, true);
  }
}
