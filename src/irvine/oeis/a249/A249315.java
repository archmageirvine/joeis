package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249315 Number of length n+6 0..4 arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249315 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249315() {
    super(5, 7, Condition.MEAN, 1, false);
  }
}
