package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267962 Number of nX3 0..2 arrays with every repeated value in every row and column greater than the previous repeated value.
 * @author Gregory Morse
 */
public class A267962 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267962() {
    super(3, 3, Rule.INCREASING, Rule.INCREASING);
  }
}
