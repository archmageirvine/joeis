package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;

/**
 * A402938 Primes p &gt;= 5 for which the iteration of K_1(u) = (u^3 - 3*u)/2 on GF(p) collapses every element into {-1, 0, 1}.
 * @author Sean A. Irvine
 */
public class A402938 extends Sequence1 {

  // After Igor Zhuk

  private long mP = 4;

  private static long f(final long c, final long p, final long inv2) {
    final long t = c * c - 3;
    return Math.floorMod(c * Math.floorMod(t, p), p) * inv2 % p;
  }

  private static boolean is(final long p) {
    // Inverse of 2 modulo p.
    final long inv2 = (p + 1) >> 1;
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
        c = f(c, p, inv2);
      }
      if (st.get(c) == 1) {
        return false;
      }
      c = x;
      while (st.get(c) == 1) {
        st.set(c, (byte) 2);
        st.set(p - c, (byte) 2);
        c = f(c, p, inv2);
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
