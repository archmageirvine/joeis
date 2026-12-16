package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247403 Number of length n+4 0..7 arrays with no disjoint pairs in any consecutive five terms having the same sum.
 * @author Gregory Morse
 */
public class A247403 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247403() {
    super(8, 5, Condition.PAIRS, 0, false);
  }
}
