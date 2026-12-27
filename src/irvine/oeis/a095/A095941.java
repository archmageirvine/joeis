package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095941 Number of subsets of {1,2,...,n} such that every number in the set is no larger than the sum of the other numbers in the set.
 * @author Gregory Morse
 */
public class A095941 extends Sequence1 {

  private int mN = 0;
  private Z mSmaller = Z.ZERO;
  private Z mExcluded = Z.ONE;

  @Override
  public Z next() {
    // Exclude the empty set and sets whose maximum exceeds the sum of the rest.
    mSmaller = mSmaller.add(Functions.DISTINCT_PARTITIONS.z(mN++));
    mExcluded = mExcluded.add(mSmaller);
    return Z.ONE.shiftLeft(mN).subtract(mExcluded);
  }
}
