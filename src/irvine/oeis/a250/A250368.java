package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250368 Number of length n+6 0..3 arrays with every seven consecutive terms having the maximum of some three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250368 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250368() {
    super(4, 7, Condition.TIE, 3, true);
  }
}
