package irvine.oeis.a321;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DistinctPartSums;

/**
 * A321347 Number of strict integer partitions of n containing no prime powers (including 1).
 * @author Gregory Morse
 */
public class A321347 extends Sequence0 {

  private final DistinctPartSums mCounts = new DistinctPartSums(new FilterNumberSequence(1, 1, n -> n == 1 || !Predicates.PRIME_POWER.is(n)), false);
  private int mN = -1;

  @Override
  public Z next() {
    return mCounts.count(++mN);
  }
}
