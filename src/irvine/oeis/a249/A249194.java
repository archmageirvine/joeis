package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249194 Number of length n+6 0..5 arrays with no seven consecutive terms having four times the sum of any three elements equal to three times the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249194 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249194() {
    super(6, 7, Condition.MEAN, 3, false);
  }
}
