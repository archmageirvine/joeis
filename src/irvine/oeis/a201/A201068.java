package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201068 Number of nX4 0..6 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201068 extends LambdaSequence {

  /** Construct the sequence. */
  public A201068() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 4, 7));
  }
}
