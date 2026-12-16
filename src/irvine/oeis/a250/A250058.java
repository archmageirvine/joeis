package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250058 Number of length n+6 0..7 arrays with no seven consecutive terms having the maximum of any two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250058 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250058() {
    super(8, 7, Condition.TIE, 2, false);
  }
}
