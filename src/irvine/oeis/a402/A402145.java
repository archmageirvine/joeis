package irvine.oeis.a402;

import irvine.oeis.CompositionGrowthCounts;
import irvine.oeis.LambdaSequence;

/**
 * A402145 Number of integer compositions of n that have 1-based restricted growth and whose reverse also has 1-based restricted growth.
 * @author Gregory Morse
 */
public class A402145 extends LambdaSequence {

  /** Construct the sequence. */
  public A402145() {
    super(1, n -> CompositionGrowthCounts.reversible(Math.toIntExact(n)));
  }
}
