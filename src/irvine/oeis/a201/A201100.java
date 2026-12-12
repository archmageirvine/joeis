package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201100 Number of nX7 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201100 extends LambdaSequence {

  /** Construct the sequence. */
  public A201100() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 7, 8));
  }
}
