package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250013 Number of length n+5 0..7 arrays with no six consecutive terms having the maximum of any three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250013 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250013() {
    super(8, 6, Condition.TIE, 3, false);
  }
}
