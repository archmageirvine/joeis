package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249318 Number of length n+6 0..7 arrays with no seven consecutive terms having six times any element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249318 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249318() {
    super(8, 7, Condition.MEAN, 1, false);
  }
}
