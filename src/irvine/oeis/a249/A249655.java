package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249655 Number of length n+4 0..7 arrays with every five consecutive terms having four times some element equal to the sum of the remaining four.
 * @author Gregory Morse
 */
public class A249655 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249655() {
    super(8, 5, Condition.MEAN, 1, true);
  }
}
