package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247923 Number of length n+4 0..4 arrays with some disjoint pairs in every consecutive five terms having the same sum.
 * @author Gregory Morse
 */
public class A247923 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247923() {
    super(5, 5, Condition.PAIRS, 0, true);
  }
}
