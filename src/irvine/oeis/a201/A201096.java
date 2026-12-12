package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201096 Number of nX3 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201096 extends LambdaSequence {

  /** Construct the sequence. */
  public A201096() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 3, 8));
  }
}
