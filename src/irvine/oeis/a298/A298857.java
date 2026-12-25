package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.partition.DistinctPartSums;

/**
 * A298857 Number of partitions of the n-th tetrahedral number into distinct tetrahedral numbers.
 * @author Gregory Morse
 */
public class A298857 extends Sequence0 {
  private final DistinctPartSums mCounts = new DistinctPartSums(new LambdaSequence(1, A298857::tetrahedral), false);
  private int mN = -1;

  private static Z tetrahedral(final long n) {
    return Z.valueOf(n).multiply(n + 1).multiply(n + 2).divide(6);
  }

  @Override
  public Z next() {
    return mCounts.count(tetrahedral(++mN).intValueExact());
  }
}
