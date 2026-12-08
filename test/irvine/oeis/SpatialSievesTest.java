package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a096.A096509;
import irvine.oeis.a309.A309362;
import irvine.oeis.a326.A326757;
import irvine.oeis.a326.A326758;
import irvine.oeis.a326.A326759;
import irvine.oeis.a326.A326764;
import junit.framework.TestCase;

/**
 * Literal checks for segmented prime powers and the thirteen queen lines.
 * @author Gregory Morse
 */
public class SpatialSievesTest extends TestCase {

  private static boolean isPrimePower(final int n) {
    if (n < 2) {
      return false;
    }
    for (int p = 2; p * p <= n; ++p) {
      if (n % p == 0) {
        int q = n;
        do {
          q /= p;
        } while (q % p == 0);
        return q == 1;
      }
    }
    return true;
  }

  public void testPrimePowerSegments() {
    final int limit = 67000;
    final boolean[] flags = new boolean[limit + 20];
    for (int n = 2; n < flags.length; ++n) {
      flags[n] = isPrimePower(n);
    }
    final A096509 sequence = new A096509();
    for (int n = 1; n <= limit; ++n) {
      final int r = (int) Math.ceil(Math.log(n));
      int count = 0;
      for (int k = Math.max(2, n - r); k <= n + r; ++k) {
        if (flags[k]) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), sequence.next());
    }
  }

  private static boolean attacks(final int x, final int y, final int z, final int[] p) {
    final int dx = Math.abs(x - p[0]);
    final int dy = Math.abs(y - p[1]);
    final int dz = Math.abs(z - p[2]);
    final int m = Math.max(dx, Math.max(dy, dz));
    return (dx == 0 || dx == m) && (dy == 0 || dy == m) && (dz == 0 || dz == m);
  }

  public void testLiteralCubeAndZeros() {
    final List<int[]> earlier = new ArrayList<>();
    final A326764 seq = new A326764();
    final A326757 xs = new A326757();
    final A326758 ys = new A326758();
    final A326759 zs = new A326759();
    final A309362 flat = new A309362();
    for (int s = 0; s <= 16; ++s) {
      for (int xy = 0; xy <= s; ++xy) {
        for (int x = 0; x <= xy; ++x) {
          final int y = xy - x;
          final int z = s - xy;
          final BitSet used = new BitSet();
          for (final int[] p : earlier) {
            if (attacks(x, y, z, p)) {
              used.set(p[3]);
            }
          }
          final int mex = used.nextClearBit(0);
          assertEquals(Z.valueOf(mex), seq.next());
          if (mex == 0) {
            assertEquals(Z.valueOf(x), xs.next());
            assertEquals(Z.valueOf(y), ys.next());
            assertEquals(Z.valueOf(z), zs.next());
            assertEquals(Z.valueOf(earlier.size()), flat.next());
          }
          earlier.add(new int[] {x, y, z, mex});
        }
      }
    }
  }
}
