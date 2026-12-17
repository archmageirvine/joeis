package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267954 Number of nX4 0..2 arrays with every repeated value in every row and column unequal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267954 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267954() {
    super(4, 3, Rule.DIFFERENT, Rule.DIFFERENT);
  }
}
