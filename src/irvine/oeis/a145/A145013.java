package irvine.oeis.a145;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.LambdaSequence;

/**
 * A145013 One quarter of the number of n X n nonnegative integer arrays with every 2 X 2 subblock summing to 3.
 * @author Gregory Morse
 */
public class A145013 extends LambdaSequence {

  /** Construct the sequence. */
  public A145013() {
    super(2, n -> FixedTwoByTwoSum.count(Math.toIntExact(n), Math.toIntExact(n), 3).shiftRight(2));
  }
}
