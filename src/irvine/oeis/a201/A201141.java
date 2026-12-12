package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201141 Number of nX7 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201141 extends LambdaSequence {

  /** Construct the sequence. */
  public A201141() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 7, 6));
  }
}
