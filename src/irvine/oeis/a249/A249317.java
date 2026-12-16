package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249317 Number of length n+6 0..6 arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249317 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249317() {
    super(7, 7, Condition.MEAN, 1, false);
  }
}
