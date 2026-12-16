package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249878 Number of length n+6 0..3 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249878 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249878() {
    super(4, 7, Condition.TIE, 3, false);
  }
}
