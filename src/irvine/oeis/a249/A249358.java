package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249358 Number of length n+6 0..7 arrays with every seven consecutive terms having six times some element equal to the sum of the remaining six.
 * @author Gregory Morse
 */
public class A249358 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249358() {
    super(8, 7, Condition.MEAN, 1, true);
  }
}
