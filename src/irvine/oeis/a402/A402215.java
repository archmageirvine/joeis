package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A402215 allocated for Colin M Ready.
 * @author Sean A. Irvine
 */
public class A402215 extends Sequence1 {

  private long mA = 0;
  private int mN = 0;
  private final DynamicLongArray mFirsts = new DynamicLongArray();

  private static int count(final long a) {
    int count = 0;
    for (long l = 1; 4 * l * l * l <= a; ++l) {
      for (long k = l; k * k * k + 3 * k * k * l <= a; ++k) {
        for (long j = k; ; ++j) {
          final long numerator = a - j * k * l;
          if (numerator <= 0) {
            break;
          }
          final long denominator = j * k + j * l + k * l;
          if (numerator < j * denominator) {
            break;
          }
          if (numerator % denominator == 0) {
            ++count;
          }
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      ++mA;
      final int c = count(mA);
      if (c > 0 && mFirsts.get(c) == 0) {
        mFirsts.set(c, mA);
      }
    }
    return Z.valueOf(mFirsts.get(mN)).multiply2();
  }
}
