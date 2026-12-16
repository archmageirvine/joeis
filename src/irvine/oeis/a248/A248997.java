package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248997 Number of length n+4 0..4 arrays with no five consecutive terms having two times the sum of any three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A248997 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248997() {
    super(5, 5, Condition.MEAN, 2, false);
  }
}
