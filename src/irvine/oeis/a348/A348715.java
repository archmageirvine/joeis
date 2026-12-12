package irvine.oeis.a348;

import irvine.oeis.DivisorMeanPartitions;
import irvine.oeis.DivisorMeanPartitions.Mean;
import irvine.oeis.FilterNumberSequence;

/**
 * A348715 Numbers whose divisors can be partitioned into two disjoint sets without singletons whose harmonic means are both integers.
 * @author Gregory Morse
 */
public class A348715 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A348715() {
    super(1, n -> DivisorMeanPartitions.hasBisection(n, Mean.HARMONIC));
  }
}
