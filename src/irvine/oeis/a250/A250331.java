package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250331 Number of length n+5 0..3 arrays with every six consecutive terms having the maximum of some three terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A250331 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250331() {
    super(4, 6, Condition.TIE, 3, true);
  }
}
