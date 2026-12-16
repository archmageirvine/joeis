package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250369 Number of length n+6 0..4 arrays with every seven consecutive terms having the maximum of some three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250369 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250369() {
    super(5, 7, Condition.TIE, 3, true);
  }
}
