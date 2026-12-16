package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249170 Number of length n+6 0..7 arrays with every seven consecutive terms having four times the sum of some three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249170 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249170() {
    super(8, 7, Condition.MEAN, 3, true);
  }
}
