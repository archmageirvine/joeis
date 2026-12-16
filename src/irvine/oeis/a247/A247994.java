package irvine.oeis.a247;

import irvine.oeis.MultisetWindowSequence;

/**
 * A247994 Number of length n+5 0..7 arrays with no disjoint triples in any consecutive six terms having the same sum.
 * @author Gregory Morse
 */
public class A247994 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A247994() {
    super(8, 6, Condition.MEAN, 3, false);
  }
}
