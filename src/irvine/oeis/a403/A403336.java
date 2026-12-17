package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;

/**
 * A403336 Primes p &gt;= 5, p != 7, for which the iteration of K_6(u) = (u^3 - 43*u)/42 on GF(p) collapses every element into {-1, 0, 1}.
 * @author Sean A. Irvine
 */
public class A403336 extends Sequence1 {

  // After Igor Zhuk

  private long mP = 4;

  private static long f(final long c, final long p, final long inv42) {
    final long t = c * c - 43;
    return Math.floorMod(c * Math.floorMod(t, p), p) * inv42 % p;
  }

  private static boolean is(final long p) {
    if (p == 7) {
      return false;
    }
    final long h = p >> 1;
    if (LongUtils.modPow(85, h, p) == 1) {
      return false;
    }
    if (LongUtils.modPow(127, h, p) == 1 && LongUtils.modPow(-41, h, p) == 1) {
      return false;
    }
    // Inverse of 6 modulo p.
    final long inv42 = LongUtils.modInverse(42, p);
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
        c = f(c, p, inv42);
      }
      if (st.get(c) == 1) {
        return false;
      }
      c = x;
      while (st.get(c) == 1) {
        st.set(c, (byte) 2);
        st.set(p - c, (byte) 2);
        c = f(c, p, inv42);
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
