package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A258259 Number of partitions of n into distinct parts less than or equal to n/2.
 * @author Gregory Morse
 */
public class A258259 extends Sequence0 {

  private int mN = -1;
  private Z mExcluded = Z.ZERO;

  @Override
  public Z next() {
    // At most one part can exceed n/2. Remove it, leaving a distinct partition.
    if ((++mN & 1) != 0) {
      mExcluded = mExcluded.add(Functions.DISTINCT_PARTITIONS.z(mN / 2));
    }
    return Functions.DISTINCT_PARTITIONS.z(mN).subtract(mExcluded);
  }
}
