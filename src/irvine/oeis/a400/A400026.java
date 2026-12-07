package irvine.oeis.a400;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.util.array.LongDynamicByteArray;

/**
 * A400026 Primes p such that every trajectory of T(x) = x^2*(x^6 - 7*x^4 + 14*x^2 - 7)^2 in GF(p) eventually reaches one of the two fixed points 0 or 1.
 * @author Sean A. Irvine
 */
public class A400026 extends A000040 {

  // After Igor Zhuk

  private long f(final long c, final long p) {
    final long x2 = (c * c) % p;
    final long t = ((x2 - 7) * x2 + 14) % p;
    final long v7 = (c * (((t * x2) % p) - 7)) % p;
    return (v7 * v7) % p;
  }

  private boolean is(final long p) {
    final LongDynamicByteArray state = new LongDynamicByteArray();
    state.set(0, (byte) 2);
    state.set(1, (byte) 2);
    state.set(p - 1, (byte) 2);
    for (long x = 1; x < p >>> 1; ++x) {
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
      if (state.get(curr) == 1) {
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
