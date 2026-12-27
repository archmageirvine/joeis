package irvine.oeis.a340;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence0;

/**
 * A340015 a(n) is the least even number not used earlier and equal to the sum of the odd digits of the terms up to and including a(n), if such a number exists; otherwise, a(n) is the least odd number not occurring earlier.
 * @author Gregory Morse
 */
public class A340015 extends Sequence0 {

  private final Set<Long> mEven = new HashSet<>();
  private long mSum = 0;
  private long mOdd = 1;

  private static long oddSum(final long n) {
    return ZUtils.iterate(n, 0L, (s, d, e) -> s + ((d & 1) == 0 ? 0 : d));
  }

  @Override
  public Z next() {
    // A nonnegative long has at most 19 decimal digits.
    for (long d = mSum & 1; d <= 171; d += 2) {
      final long k = mSum + d;
      if (oddSum(k) == d && mEven.add(k)) {
        mSum = k;
        return Z.valueOf(k);
      }
    }
    final long k = mOdd;
    mOdd += 2;
    mSum += oddSum(k);
    return Z.valueOf(k);
  }
}
