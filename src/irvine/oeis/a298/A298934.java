package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000290;
import irvine.oeis.a000.A000578;
import irvine.oeis.partition.DistinctPartSums;

/**
 * A298934 Number of partitions of n^2 into distinct cubes.
 * @author Gregory Morse
 */
public class A298934 extends Sequence0 {

  private final DistinctPartSums mCounts = new DistinctPartSums(new A000578().skip(), false);
  private final A000290 mTargets = new A000290();

  @Override
  public Z next() {
    return mCounts.count(mTargets.next().intValueExact());
  }
}
