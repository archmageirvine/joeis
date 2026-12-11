package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201135 Number of n X n 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201135 extends LambdaSequence {

  /** Construct the sequence. */
  public A201135() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), Math.toIntExact(n), 6));
  }
}
