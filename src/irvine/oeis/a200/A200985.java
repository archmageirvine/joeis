package irvine.oeis.a200;

import irvine.oeis.BalancedMonotoneArray;
import irvine.oeis.LambdaSequence;

/**
 * A200985 Number of nX3 0..4 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A200985 extends LambdaSequence {

  /** Construct the sequence. */
  public A200985() {
    super(1, n -> BalancedMonotoneArray.count(Math.toIntExact(n), 3, 5));
  }
}
