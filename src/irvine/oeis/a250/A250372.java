package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250372 Number of length n+6 0..7 arrays with every seven consecutive terms having the maximum of some three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250372 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250372() {
    super(8, 7, Condition.TIE, 3, true);
  }
}
