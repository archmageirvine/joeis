package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250370 Number of length n+6 0..5 arrays with every seven consecutive terms having the maximum of some three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A250370 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250370() {
    super(6, 7, Condition.TIE, 3, true);
  }
}
