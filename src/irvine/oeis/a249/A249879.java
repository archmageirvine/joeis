package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249879 Number of length n+6 0..4 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249879 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249879() {
    super(5, 7, Condition.TIE, 3, false);
  }
}
