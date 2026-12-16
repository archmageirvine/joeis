package irvine.oeis.a250;

import irvine.oeis.MultisetWindowSequence;

/**
 * A250053 Number of length n+6 0..2 arrays with no seven consecutive terms having the maximum of any two terms equal to the minimum of the remaining five terms.
 * @author Gregory Morse
 */
public class A250053 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A250053() {
    super(3, 7, Condition.TIE, 2, false);
  }
}
