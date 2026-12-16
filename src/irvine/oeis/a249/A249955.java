package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249955 Number of length n+5 0..3 arrays with no six consecutive terms having the maximum of any two terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249955 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249955() {
    super(4, 6, Condition.TIE, 2, false);
  }
}
