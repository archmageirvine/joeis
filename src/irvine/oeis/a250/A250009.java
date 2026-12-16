package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250009 Number of length n+5 0..3 arrays with no six consecutive terms having the maximum of any three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250009 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250009() {
    super(4, 6, Condition.TIE, 3, false);
  }
}
