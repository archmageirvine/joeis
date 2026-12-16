package irvine.oeis.a248;

import irvine.oeis.MultisetWindowSequence;

/**
 * A248986 Number of length n+4 0..7 arrays with every five consecutive terms having two times the sum of some three elements equal to three times the sum of the remaining two.
 * @author Gregory Morse
 */
public class A248986 extends MultisetWindowSequence {

  /** Construct the sequence. */
  public A248986() {
    super(8, 5, Condition.MEAN, 2, true);
  }
}
