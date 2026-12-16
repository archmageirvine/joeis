package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249880 Number of length n+6 0..5 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249880 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249880() {
    super(6, 7, Condition.TIE, 3, false);
  }
}
