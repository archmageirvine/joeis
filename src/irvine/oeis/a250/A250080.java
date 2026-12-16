package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250080 Number of length n+5 0..7 arrays with every six consecutive terms having the maximum of some two terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250080 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250080() {
    super(8, 6, Condition.TIE, 2, true);
  }
}
