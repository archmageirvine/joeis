package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248998 Number of length n+4 0..5 arrays with no five consecutive terms having two times the sum of any three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A248998 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248998() {
    super(6, 5, Condition.MEAN, 2, false);
  }
}
