package irvine.oeis.a377;

import irvine.oeis.DivisorBisection;
import irvine.oeis.FilterNumberSequence;

/**
 * A377156 Numbers k such that the set of divisors of k that are Zumkeller numbers can be partitioned into two disjoint subsets with equal sum.
 * @author Gregory Morse
 */
public class A377156 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A377156() {
    super(1, new DivisorBisection.ZumkellerDivisorTest()::test);
  }
}
