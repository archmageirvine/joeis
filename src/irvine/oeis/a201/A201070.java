package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201070 Number of nX6 0..6 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201070 extends LambdaSequence {

  /** Construct the sequence. */
  public A201070() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 6, 7));
  }
}
