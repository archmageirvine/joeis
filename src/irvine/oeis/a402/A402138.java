package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.CompositionGrowthCounts;
import irvine.oeis.LambdaSequence;

/**
 * A402138 Number of integer compositions of n not comprising a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402138 extends LambdaSequence {

  /** Construct the sequence. */
  public A402138() {
    super(1, n -> Z.ONE.shiftLeft(n - 1).subtract(CompositionGrowthCounts.growth(Math.toIntExact(n))));
  }
}
