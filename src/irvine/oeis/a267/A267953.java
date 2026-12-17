package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267953 Number of nX3 0..2 arrays with every repeated value in every row and column unequal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267953 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267953() {
    super(3, 3, Rule.DIFFERENT, Rule.DIFFERENT);
  }
}
