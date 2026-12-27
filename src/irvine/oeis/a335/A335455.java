package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionGrowthCounts;
import irvine.oeis.LambdaSequence;

/**
 * A335455 Number of compositions of n with some part appearing more than twice.
 * @author Gregory Morse
 */
public class A335455 extends LambdaSequence {

  /** Construct the sequence. */
  public A335455() {
    super(0, n -> n == 0 ? Z.ZERO : Z.ONE.shiftLeft(n - 1).subtract(CompositionGrowthCounts.twice(Math.toIntExact(n))));
  }
}
