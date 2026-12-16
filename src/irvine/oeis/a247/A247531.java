package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247531 Number of length n+3 0..6 arrays with some disjoint pairs in every consecutive four terms having the same sum.
 * @author Gregory Morse
 */
public class A247531 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247531() {
    super(7, 4, Condition.PAIRS, 0, true);
  }
}
