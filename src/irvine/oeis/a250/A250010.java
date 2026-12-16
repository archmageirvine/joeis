package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250010 Number of length n+5 0..4 arrays with no six consecutive terms having the maximum of any three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250010 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250010() {
    super(5, 6, Condition.TIE, 3, false);
  }
}
