package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249287 Number of length n+3 0..5 arrays with no four consecutive terms having the sum of any three elements equal to three times the fourth.
 * @author Gregory Morse
 */
public class A249287 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249287() {
    super(6, 4, Condition.MEAN, 1, false);
  }
}
