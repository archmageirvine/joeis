package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A201098 Number of nX5 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201098 extends LambdaSequence {

  /** Construct the sequence. */
  public A201098() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 5, 8));
  }
}
