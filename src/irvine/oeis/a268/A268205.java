package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268205 Number of 1Xn 0..n arrays with every repeated value in every row and column greater than the previous repeated value.
 * @author Gregory Morse
 */
public class A268205 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268205() {
    super(1, 0, Rule.INCREASING, Rule.INCREASING);
  }
}
