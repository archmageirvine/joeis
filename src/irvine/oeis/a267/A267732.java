package irvine.oeis.a267;

import irvine.oeis.array.RepeatedPairs;

/**
 * A267732 Number of nX5 0..1 arrays with every repeated value in every row and column greater than or equal to the previous repeated value.
 * @author Gregory Morse
 */
public class A267732 extends RepeatedPairs {

  /** Construct the sequence. */
  public A267732() {
    super(5, 2, Rule.WEAK, Rule.WEAK);
  }
}
