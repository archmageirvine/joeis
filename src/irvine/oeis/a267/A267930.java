package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267930 Number of nX3 0..3 arrays with every repeated value in every row and column greater than the previous repeated value.
 * @author Gregory Morse
 */
public class A267930 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267930() {
    super(3, 4, Rule.INCREASING, Rule.INCREASING);
  }
}
