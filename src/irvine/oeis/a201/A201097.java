package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201097 Number of nX4 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201097 extends LambdaSequence {

  /** Construct the sequence. */
  public A201097() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 4, 8));
  }
}
