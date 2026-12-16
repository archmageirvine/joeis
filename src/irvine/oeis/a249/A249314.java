package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249314 Number of length n+6 0..3 arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249314 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249314() {
    super(4, 7, Condition.MEAN, 1, false);
  }
}
