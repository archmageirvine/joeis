package irvine.oeis.a145;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.LambdaSequence;

/**
 * A145012 Half the number of n X n nonnegative integer arrays with every 2 X 2 subblock summing to 2.
 * @author Gregory Morse
 */
public class A145012 extends LambdaSequence {

  /** Construct the sequence. */
  public A145012() {
    super(2, n -> FixedTwoByTwoSum.count(Math.toIntExact(n), Math.toIntExact(n), 2).divide2());
  }
}
