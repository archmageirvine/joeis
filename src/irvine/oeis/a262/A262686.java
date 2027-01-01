package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicLongArray;

/**
 * A262686 a(n) = largest number k such that k - d(k) = n, or 0 if no such number exists, where d(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A262686 extends Sequence0 {

  private final LongDynamicLongArray mLasts = new LongDynamicLongArray();
  private long mN = -1;
  private long mM = 0;

  @Override
  public Z next() {
    ++mN;
    // tau(k) <= k/2 + 1, so k - tau(k) = n implies k <= 2(n + 1).
    while (mM < 2 * (mN + 1)) {
      final long v = ++mM - Functions.SIGMA0.l(mM);
      mLasts.set(v, mM);
    }
    return Z.valueOf(mLasts.get(mN));
  }
}
