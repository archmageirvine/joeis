package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267963 Number of n X 4 0..2 arrays with every repeated value in every row and column greater than the previous repeated value.
 * @author Gregory Morse
 */
public class A267963 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267963() {
    super(4, 3, Rule.INCREASING, Rule.INCREASING);
  }
}
