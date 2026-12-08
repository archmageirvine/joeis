package irvine.oeis.a145;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.LambdaSequence;

/**
 * A145014 Number of n X n nonnegative integer arrays with every 2 X 2 subblock summing to 4.
 * @author Gregory Morse
 */
public class A145014 extends LambdaSequence {

  /** Construct the sequence. */
  public A145014() {
    super(2, n -> FixedTwoByTwoSum.count(Math.toIntExact(n), Math.toIntExact(n), 4));
  }
}
