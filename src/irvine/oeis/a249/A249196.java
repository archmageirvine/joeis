package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249196 Number of length n+6 0..7 arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249196 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249196() {
    super(8, 7, Condition.MEAN, 3, false);
  }
}
