package irvine.oeis.a254;

import irvine.oeis.MultisetWindowSequence;

/**
 * A254697 Number of length n+4 0..7 arrays with every five consecutive terms having the maximum of some two terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A254697 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A254697() {
    super(8, 5, Condition.TIE, 2, true);
  }
}
