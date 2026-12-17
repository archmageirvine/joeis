package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268010 Number of 1Xn 0..n arrays with every repeated value in every row and column unequal to the previous repeated value, and new values introduced in row-major sequential order.
 * @author Gregory Morse
 */
public class A268010 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268010() {
    super(1, 0, Rule.DIFFERENT, Rule.DIFFERENT);
  }
}
