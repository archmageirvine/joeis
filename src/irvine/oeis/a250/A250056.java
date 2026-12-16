package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250056 Number of length n+6 0..5 arrays with no seven consecutive terms having the maximum of any two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250056 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250056() {
    super(6, 7, Condition.TIE, 2, false);
  }
}
