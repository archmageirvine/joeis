package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250011 Number of length n+5 0..5 arrays with no six consecutive terms having the maximum of any three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250011 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250011() {
    super(6, 6, Condition.TIE, 3, false);
  }
}
