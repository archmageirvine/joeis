package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248064 Number of length n+5 0..4 arrays with some disjoint triples in each consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A248064 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248064() {
    super(5, 6, Condition.MEAN, 3, true);
  }
}
