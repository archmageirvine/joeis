package irvine.oeis.a402;

import irvine.oeis.CompositionGrowthCounts;
import irvine.oeis.LambdaSequence;

/**
 * A402140 Number of integer compositions of n that cover an initial interval of positive integers but are not a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402140 extends LambdaSequence {

  /** Construct the sequence. */
  public A402140() {
    super(1, n -> CompositionGrowthCounts.covers(Math.toIntExact(n)).subtract(CompositionGrowthCounts.growth(Math.toIntExact(n))));
  }
}
