package irvine.oeis.a401;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A401850 Number of sets {u, v, w} of vectors in Z^3 with u + v + w = 0 and |u|^2 = |v|^2 = |w|^2 = 2*n.
 * @author Sean A. Irvine
 */
public class A401850 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long nn = 2L * ++mN;
    final long r = Functions.SQRT.i(nn);

    // Enumerate all lattice polongs on the sphere.
    final ArrayList<long[]> v = new ArrayList<>();
    for (long x = -r; x <= r; ++x) {
      for (long y = -r; y <= r; ++y) {
        final long t = nn - x * x - y * y;
        if (t < 0) {
          continue;
        }
        final long z = Functions.SQRT.l(t);
        if (z * z == t) {
          v.add(new long[] {x, y, z});
          if (z != 0) {
            v.add(new long[] {x, y, -z});
          }
        }
      }
    }

    // Count ordered pairs having dot product -n.
    long count = 0;
    for (final long[] u : v) {
      for (final long[] w : v) {
        if (u[0] * w[0] + u[1] * w[1] + u[2] * w[2] == -mN) {
          ++count;
        }
      }
    }
    return Z.valueOf(count / 6);
  }
}
