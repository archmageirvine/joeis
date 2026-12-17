package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267733 Number of nX6 0..1 arrays with every repeated value in every row and column greater than or equal to the previous repeated value.
 * @author Gregory Morse
 */
public class A267733 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267733() {
    super(6, 2, Rule.WEAK, Rule.WEAK);
  }
}
