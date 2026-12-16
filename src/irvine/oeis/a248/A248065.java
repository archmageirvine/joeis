package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248065 Number of length n+5 0..5 arrays with some disjoint triples in each consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248065 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248065() {
    super(6, 6, Condition.MEAN, 3, true);
  }
}
