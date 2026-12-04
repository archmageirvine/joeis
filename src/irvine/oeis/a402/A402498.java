package irvine.oeis.a402;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicArray;
import irvine.util.array.LongDynamicLongArray;

/**
 * A402498 Number of S_4-symmetric unrestricted 4-dimensional vector partitions of (n, n, n, n).
 * @author Sean A. Irvine
 */
public class A402498 extends Sequence0 {

  private int mN = -1;
  private final DynamicArray<Z> mA = new DynamicArray<>();
  private final DynamicArray<Z> mB = new DynamicArray<>();

  private static long c(final long w) {
    long ans = 2 + w / 3 - (w % 4 == 0 ? 1 : 0);
    if (w % 3 == 0) {
      final long m = w / 3;
      final long k = m / 2;
      final long h = (m + 1) / 2;
      ans += h + (k + 1) * h - k * (k + 1) / 2 - (m / 3 + (m % 4 != 0 ? 1 : 0));
    }
    if (w % 6 == 0 && w >= 36) {
      final long target = w / 6 - 6;
      final LongDynamicLongArray dp = new LongDynamicLongArray();
      dp.set(0, 1L);
      for (long part = 1; part <= 4; ++part) {
        for (long i = part; i <= target; ++i) {
          dp.add(i, dp.get(i - part));
        }
      }
      ans += dp.get(target);
    }
    return ans;
  }

  /** Construct the sequence. */
  public A402498() {
    mA.set(0, Z.ONE);
  }

  private Z getA(final int n) {
    final Z v = mA.get(n);
    return v == null ? Z.ZERO : v;
  }

  @Override
  public Z next() {
    ++mN;
    if (mN == 0) {
      return Z.ONE;
    }

    // b(n) = sum_{d|n} d * c(d)
    Z bn = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      bn = bn.add(d.multiply(c(d.longValue())));
    }
    mB.set(mN, bn);

    // a(n) = sum_{k=1..n} b(k)*a(n-k) / n
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mB.get(k).multiply(getA(mN - k)));
    }

    final Z an = sum.divide(mN);
    mA.set(mN, an);
    return an;
  }
}
