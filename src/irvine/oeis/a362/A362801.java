package irvine.oeis.a362;

import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A362801 Numbers whose set of divisors can be partitioned into disjoint parts, all of length &gt; 1 and having integer harmonic mean.
 * @author Gregory Morse
 */
public class A362801 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A362801() {
    super(1, DivisorMeanPartitions::hasHarmonicPartition);
  }
}
