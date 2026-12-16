package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250054 Number of length n+6 0..3 arrays with no seven consecutive terms having the maximum of any two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250054 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250054() {
    super(4, 7, Condition.TIE, 2, false);
  }
}
