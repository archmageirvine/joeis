package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.partition.DistinctPartSums;

/**
 * A290327 Total number of parts in all partitions of n into distinct Lucas numbers (beginning with 1) (A000204).
 * @author Gregory Morse
 */
public class A290327 extends Sequence1 {
  private final DistinctPartSums mCounts = new DistinctPartSums(new LambdaSequence(1, n -> Functions.LUCAS.z(n)), true);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounts.totalParts(++mN);
  }
}
