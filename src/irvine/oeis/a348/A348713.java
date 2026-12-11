package irvine.oeis.a348;

import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.DivisorMeanPartitions.Mean;
import irvine.oeis.FilterNumberSequence;

/**
 * A348713 Numbers whose divisors can be partitioned into two disjoint sets with equal arithmetic mean.
 * @author Gregory Morse
 */
public class A348713 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A348713() {
    super(1, n -> DivisorMeanPartitions.hasBisection(n, Mean.EQUAL));
  }
}
