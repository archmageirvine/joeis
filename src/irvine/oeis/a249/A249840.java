package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249840 Number of length n+4 0..4 arrays with no five consecutive terms having the maximum of any two terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A249840 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249840() {
    super(5, 5, Condition.TIE, 2, false);
  }
}
