package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250334 Number of length n+5 0..6 arrays with every six consecutive terms having the maximum of some three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250334 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250334() {
    super(7, 6, Condition.TIE, 3, true);
  }
}
