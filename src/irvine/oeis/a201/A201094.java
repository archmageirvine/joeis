package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201094 Number of n X n 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201094 extends LambdaSequence {

  /** Construct the sequence. */
  public A201094() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), Math.toIntExact(n), 8));
  }
}
