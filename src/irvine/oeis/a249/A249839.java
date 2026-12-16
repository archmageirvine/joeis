package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249839 Number of length n+4 0..3 arrays with no five consecutive terms having the maximum of any two terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A249839 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249839() {
    super(4, 5, Condition.TIE, 2, false);
  }
}
