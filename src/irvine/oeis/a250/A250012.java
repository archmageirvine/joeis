package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250012 Number of length n+5 0..6 arrays with no six consecutive terms having the maximum of any three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250012 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250012() {
    super(7, 6, Condition.TIE, 3, false);
  }
}
