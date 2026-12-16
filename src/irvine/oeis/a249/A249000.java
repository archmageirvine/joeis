package irvine.oeis.a249;

import irvine.oeis.MultisetWindowSequence;

/**
 * A249000 Number of length n+4 0..7 arrays with no five consecutive terms having two times the sum of any three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A249000 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A249000() {
    super(8, 5, Condition.MEAN, 2, false);
  }
}
