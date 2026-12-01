package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a400.A400000;
import irvine.util.array.LongDynamicLongArray;

/**
 * A402516 Number of values k &lt; n for which A400000(k) = A400000(n).
 * @author Sean A. Irvine
 */
public class A402516 extends A400000 {

  private final LongDynamicLongArray mCounts = new LongDynamicLongArray();

  @Override
  public Z next() {
    return Z.valueOf(mCounts.increment(super.next().longValueExact()) - 1);
  }
}
