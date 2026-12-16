package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249956 Number of length n+5 0..4 arrays with no six consecutive terms having the maximum of any two terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249956 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249956() {
    super(5, 6, Condition.TIE, 2, false);
  }
}
