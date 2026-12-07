package irvine.oeis.a400;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.util.array.LongDynamicByteArray;

/**
 * A400024 Primes p such that the iteration of T_8(x) = (((x^2 - 2)^2 - 2)^2 - 2)^2 collapses every element of GF(p) to 1.
 * @author Sean A. Irvine
 */
public class A400024 extends A000040 {

  // After Igor Zhuk

  private long f(final long c, final long p) {
    final long v2 = (c * c - 2) % p;
    final long v4 = (v2 * v2 - 2) % p;
    final long v8 = (v4 * v4 - 2) % p;
    return (v8 * v8) % p;
  }

  private boolean is(final long p) {
    if (p == 2) {
      return false;
    }
    if (p % 12 == 7) {
      return false;
    }
    final LongDynamicByteArray state = new LongDynamicByteArray();
    state.set(1, (byte) 2);
    state.set(p - 1, (byte) 2);
    for (long x = 0; x < p / 2; ++x) {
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
