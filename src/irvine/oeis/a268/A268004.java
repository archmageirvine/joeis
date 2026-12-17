package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268004 Number of 1Xn 0..n arrays with every repeated value in every row and column equal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A268004 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268004() {
    super(1, 0, Rule.SAME, Rule.SAME);
  }
}
