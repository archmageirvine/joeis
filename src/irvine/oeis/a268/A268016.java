package irvine.oeis.a268;

import irvine.oeis.array.RepeatedPairs;

/**
 * A268016 Number of nX4 0..2 arrays with every repeated value in every row and column greater than or equal to the previous repeated value.
 * @author Gregory Morse
 */
public class A268016 extends RepeatedPairs {

  /** Construct the sequence. */
  public A268016() {
    super(4, 3, Rule.WEAK, Rule.WEAK);
  }
}
