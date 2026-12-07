package irvine.oeis.a400;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.util.array.LongDynamicByteArray;

/**
 * A400025 Primes p such that the iteration of T_9(x) = V_9(x)^2 (where V_9(x) = V_3(V_3(x)) and V_3(x) = x*(x^2 - 3) is the monic Chebyshev polynomial of degree 3) collapses every element of GF(p) to 0.
 * @author Sean A. Irvine
 */
public class A400025 extends A000040 {

  // After Igor Zhuk

  private long f(final long c, final long p) {
    final long v3 = c * ((c * c - 3) % p) % p;
    final long v9 = v3 * ((v3 * v3 - 3) % p) % p;
    return (v9 * v9) % p;
  }

  private boolean is(final long p) {
    if (p > 2) {
      final long r = p % 12;
      if (r != 1 && r != 11) {
        return false;
      }
    }
    final LongDynamicByteArray state = new LongDynamicByteArray();
    state.set(0, (byte) 2);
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
