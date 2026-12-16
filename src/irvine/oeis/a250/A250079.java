package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250079 Number of length n+5 0..6 arrays with every six consecutive terms having the maximum of some two terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250079 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250079() {
    super(7, 6, Condition.TIE, 2, true);
  }
}
