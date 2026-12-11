package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201139 Number of nX5 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201139 extends LambdaSequence {

  /** Construct the sequence. */
  public A201139() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 5, 6));
  }
}
