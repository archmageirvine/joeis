package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247924 Number of length n+4 0..5 arrays with some disjoint pairs in every consecutive five terms having the same sum.
 * @author Gregory Morse
 */
public class A247924 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247924() {
    super(6, 5, Condition.PAIRS, 0, true);
  }
}
