package irvine.oeis.a254;

import irvine.oeis.MultisetWindowSequence;

/**
 * A254694 Number of length n+4 0..4 arrays with every five consecutive terms having the maximum of some two terms equal to the minimum of the remaining three terms.
 * @author Gregory Morse
 */
public class A254694 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A254694() {
    super(5, 5, Condition.TIE, 2, true);
  }
}
