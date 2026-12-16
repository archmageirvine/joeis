package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248999 Number of length n+4 0..6 arrays with no five consecutive terms having two times the sum of any three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A248999 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248999() {
    super(7, 5, Condition.MEAN, 2, false);
  }
}
