package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250148 Number of length n+6 0..2 arrays with every seven consecutive terms having the maximum of some two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250148 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250148() {
    super(3, 7, Condition.TIE, 2, true);
  }
}
