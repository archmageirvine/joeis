package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247532 Number of length n+3 0..7 arrays with some disjoint pairs in every consecutive four terms having the same sum.
 * @author Gregory Morse
 */
public class A247532 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247532() {
    super(8, 4, Condition.PAIRS, 0, true);
  }
}
