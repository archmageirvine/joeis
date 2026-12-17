package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267671 Number of 6Xn 0..1 arrays with every repeated value in every row unequal to the previous repeated value, and in every column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A267671 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267671() {
    super(6, 2, Rule.SAME, Rule.DIFFERENT);
  }
}
