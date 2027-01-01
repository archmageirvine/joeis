package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicArray;

/**
 * A402214 allocated for Colin M Ready.
 * @author Sean A. Irvine
 */
public class A402214 extends Sequence1 {

  private final LongDynamicArray<Z> mFirsts = new LongDynamicArray<>();
  private long mN = 0;
  private long mA = 2;

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == null) {
      ++mA;
      final long r = Functions.SQRT.l(mA);
      long cnt = 0;
      for (long x = 1; x <= r; ++x) {
        for (long y = x; y <= r; ++y) {
          final long num = mA - x * y;
          if (num <= 0) {
            continue;
          }
          final long den = x + y;
          if (num % den != 0) {
            continue;
          }
          final long z = num / den;
          if (z >= y) {
            ++cnt;
          }
        }
      }
      if (mFirsts.get(cnt) == null) {
        mFirsts.set(cnt, Z.valueOf(mA).multiply2());
      }
    }
    return mFirsts.get(mN);
  }
}
