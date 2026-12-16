package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250151 Number of length n+6 0..5 arrays with every seven consecutive terms having the maximum of some two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250151 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250151() {
    super(6, 7, Condition.TIE, 2, true);
  }
}
