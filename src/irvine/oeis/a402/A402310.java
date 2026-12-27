package irvine.oeis.a402;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;

/**
 * A402310 Primes p &gt;= 5, p != 7, for which the iteration of K_7(u) = (u^3 - 57*u)/56 on GF(p) collapses every element into {-1, 0, 1}.
 * @author Sean A. Irvine
 */
public class A402310 extends Sequence1 {

  // After Igor Zhuk

  private long mP = 4;

  private static long f(final long c, final long p, final long inv56) {
    final long t = c * c - 57;
    return Math.floorMod(c * Math.floorMod(t, p), p) * inv56 % p;
  }

  private static boolean is(final long p) {
    final long h = p >> 1;
    if (p > 5 && (LongUtils.modPow(113, h, p) != p - 1 && LongUtils.modPow(-55, h, p) != p - 1)) {
      return false;
    }
    // Inverse of 6 modulo p.
    final long inv56 = LongUtils.modInverse(56, p);
    // 0 = unvisited, 1 = currently on a path, 2 = finished.
    final LongDynamicByteArray st = new LongDynamicByteArray();
    st.set(0, (byte) 2);
    st.set(1, (byte) 2);
    st.set(p - 1, (byte) 2);
    for (long x = 2; x <= (p >> 1); ++x) {
      if (st.get(x) == 2) {
        continue;
      }
      long c = x;
      while (st.get(c) == 0) {
        st.set(c, (byte) 1);
        c = f(c, p, inv56);
      }
      if (st.get(c) == 1) {
        return false;
      }
      c = x;
      while (st.get(c) == 1) {
        st.set(c, (byte) 2);
        st.set(p - c, (byte) 2);
        c = f(c, p, inv56);
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      mP = Functions.NEXT_PRIME.l(mP);
      if (is(mP)) {
        return Z.valueOf(mP);
      }
    }
  }
}
