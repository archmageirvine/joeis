package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201137 Number of nX3 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201137 extends LambdaSequence {

  /** Construct the sequence. */
  public A201137() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 3, 6));
  }
}
