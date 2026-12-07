package irvine.oeis.a011;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A011791 Number of directed animals of size n+1 with source (0,0) on the lattice L_4 (arcs from (i,j) to (i+k,j+1), k = 0..3) that lie in the half-plane 2*i &lt;= 3*j.
 * @author Sean A. Irvine
 */
public class A011791 extends Sequence0 {

  // After Jeff Sponaugle

  private int mN = -1;

  private static long point(final int i, final int j) {
    return ((long) i << 32) | (j & 0xffffffffL);
  }

  private static int x(final long p) {
    return (int) (p >> 32);
  }

  private static int y(final long p) {
    return (int) p;
  }

  private Z grow(final ArrayList<Long> untried, final Set<Long> seen, final int size, final int n) {
    if (size == n + 1) {
      return Z.ONE;
    }
    // Each recursive call gets its own list
    final ArrayList<Long> candidates = new ArrayList<>(untried);
    Z total = Z.ZERO;
    while (!candidates.isEmpty()) {
      final long p = candidates.remove(candidates.size() - 1);
      final int i = x(p);
      final int j = y(p);
      final ArrayList<Long> added = new ArrayList<>(4);
      final ArrayList<Long> next = new ArrayList<>(candidates);
      for (int k = 0; k < 4; ++k) {
        final int a = i + k;
        final int b = j + 1;
        if (2 * a <= 3 * b) {
          final long q = point(a, b);
          if (seen.add(q)) {
            added.add(q);
            next.add(q);
          }
        }
      }
      total = total.add(grow(next, seen, size + 1, n));
      // Restore the shared seen set
      for (final long q : added) {
        seen.remove(q);
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final ArrayList<Long> untried = new ArrayList<>();
    final Set<Long> seen = new HashSet<>();
    untried.add(point(0, 0));
    seen.add(point(0, 0));
    return grow(untried, seen, 0, ++mN);
  }
}
