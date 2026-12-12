package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201138 Number of nX4 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201138 extends LambdaSequence {

  /** Construct the sequence. */
  public A201138() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 4, 6));
  }
}
