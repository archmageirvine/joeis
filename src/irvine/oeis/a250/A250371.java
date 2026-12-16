package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250371 Number of length n+6 0..6 arrays with every seven consecutive terms having the maximum of some three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250371 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250371() {
    super(7, 7, Condition.TIE, 3, true);
  }
}
