package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249877 Number of length n+6 0..2 arrays with no seven consecutive terms having the maximum of any three terms equal to the minimum of the remaining four terms.
 * @author Gregory Morse
 */
public class A249877 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249877() {
    super(3, 7, Condition.TIE, 3, false);
  }
}
