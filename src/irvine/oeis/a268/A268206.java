package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268206 Number of 2Xn 0..n arrays with every repeated value in every row and column greater than the previous repeated value.
 * @author Gregory Morse
 */
public class A268206 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268206() {
    super(2, 0, Rule.INCREASING, Rule.INCREASING);
  }
}
