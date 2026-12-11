package irvine.oeis.a200;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A200983 Number of n X n 0..4 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A200983 extends LambdaSequence {

  /** Construct the sequence. */
  public A200983() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), Math.toIntExact(n), 5));
  }
}
