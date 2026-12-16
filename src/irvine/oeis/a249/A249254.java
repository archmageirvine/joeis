package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249254 Number of length n+6 0..7 arrays with every seven consecutive terms having five times the sum of some two elements equal to two times the sum of the remaining five.
 * @author Gregory Morse
 */
public class A249254 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249254() {
    super(8, 7, Condition.MEAN, 2, true);
  }
}
