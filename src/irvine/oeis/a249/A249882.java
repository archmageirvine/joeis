package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249882 Number of length n+6 0..7 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249882 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249882() {
    super(8, 7, Condition.TIE, 3, false);
  }
}
