package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249881 Number of length n+6 0..6 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249881 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249881() {
    super(7, 7, Condition.TIE, 3, false);
  }
}
