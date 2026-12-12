package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201069 Number of n X 5 0..6 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201069 extends LambdaSequence {

  /** Construct the sequence. */
  public A201069() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 5, 7));
  }
}
