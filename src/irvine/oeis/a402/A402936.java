package irvine.oeis.a402;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.util.array.LongDynamicByteArray;

/**
 * A402936 Primes p such that every trajectory of D(x) = x^2*(x - 2)^2 in GF(p) eventually reaches a fixed point (i.e., D has no periodic cycles of length &gt;= 2 in GF(p)).
 * @author Sean A. Irvine
 */
public class A402936 extends A000040 {

  // After Igor Zhuk

  private long f(final long c, final long p) {
    final long v = (c * (c + p - 2)) % p;
    return (v * v) % p;
  }

  private boolean is(final long p) {
    final LongDynamicByteArray state = new LongDynamicByteArray();
    state.set(0, (byte) 2);
    state.set(1, (byte) 2);
    state.set(2 % p, (byte) 2);
    for (long x = 2; x < (p + 1) >>> 1; ++x) {
      if (state.get(x) == 2) {
        continue;
      }
      long curr = x;
      final ArrayList<Long> path = new ArrayList<>();
      while (state.get(curr) == 0) {
        state.set(curr, (byte) 1);
        path.add(curr);
        curr = f(curr, p);
      }
      if (state.get(curr) == 1 && f(curr, p) != curr) {
        return false;
      }
      for (final long u : path) {
        state.set(u, (byte) 2);
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      if (p.bitLength() > 31) {
        // curr^2 is dangerous in long (see "is")
        throw new UnsupportedOperationException();
      }
      if (is(p.longValueExact())) {
        return p;
      }
    }
  }
}
