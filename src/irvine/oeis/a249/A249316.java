package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249316 Number of length n+6 0..5 arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249316 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249316() {
    super(6, 7, Condition.MEAN, 1, false);
  }
}
