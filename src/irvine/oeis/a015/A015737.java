package irvine.oeis.a015;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A015737 Number of 3's in partitions of n into distinct parts.
 * @author Sean A. Irvine
 */
public class A015737 extends Sequence1 {

  private int mN = 0;

  protected int target() {
    return 3;
  }

  @Override
  public Z next() {
    // Removing the target leaves a distinct partition not containing it.
    Z sum = Z.ZERO;
    for (int k = ++mN % target(); k < mN; k += target()) {
      sum = Functions.DISTINCT_PARTITIONS.z(k).subtract(sum);
    }
    return sum;
  }
}
