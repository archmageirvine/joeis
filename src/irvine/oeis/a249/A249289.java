package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249289 Number of length n+3 0..7 arrays with no four consecutive terms having the sum of any three elements equal to three times the fourth.
 * @author Gregory Morse
 */
public class A249289 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249289() {
    super(8, 4, Condition.MEAN, 1, false);
  }
}
