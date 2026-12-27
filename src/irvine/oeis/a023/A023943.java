package irvine.oeis.a023;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008408;

/**
 * A023943 Theta series of laminated lattice LAMBDA_21.
 * @author Gregory Morse
 */
public class A023943 extends Sequence0 {

  // The orthogonal complement of sqrt(2) A3 in the Leech lattice. Project
  // onto three minimal vectors with mutual inner products 2. Leech shells
  // are spherical 11-designs, so these seven projection moments are known.
  private static final int[][] POWERS = {{0, 0, 0}, {0, 0, 2}, {0, 0, 4}, {1, 1, 2}, {0, 2, 4}, {1, 1, 4}, {2, 2, 4}};
  // Gaussian moments by pairings with diagonal 4 and off-diagonal 2.
  private static final int[] GAUSSIAN = {1, 4, 48, 16, 384, 288, 4608};
  // Representatives modulo permuting and negating (0,x,y,z), then
  // subtracting the first coordinate. These are all orbits of spread <= 2.
  private static final int[][] REPS = {{0, 0, 0}, {0, 0, 1}, {0, 0, 2}, {0, 1, 1}, {0, 1, 2}, {0, 2, 2}, {1, 1, 2}};
  // 288 times the inverse of M[i,j] = sum of monomial i over orbit j.
  private static final int[][] INVERSE = {
    {288, -1212, 948, -162, -336, -180, 54},
    {0, 316, -395, 72, 158, 102, -30},
    {0, -16, 20, 9, -8, -12, 3},
    {0, -128, 256, -96, -112, -72, 24},
    {0, 44, -55, -24, 22, 30, -6},
    {0, -22, 26, 15, -8, -18, 3},
    {0, -112, 140, 48, -56, -60, 12}
  };
  private final A008408 mLeech = new A008408();
  private final List<Z[]> mShells = new ArrayList<>();

  private Z count(final int n, final int x, final int y, final int z) {
    final int[] v = {0, x, y, z};
    int m = n;
    while (m >= 0) {
      Arrays.sort(v);
      final int spread = v[3] - v[0];
      if (spread <= 2) {
        if (m == n) {
          return Z.ZERO; // These are the unknowns in the current moment system.
        }
        for (int j = 0; j < REPS.length; ++j) {
          final int[] r = REPS[j];
          if (r[2] == spread && ((r[0] == v[1] - v[0] && r[1] == v[2] - v[0]) || (r[0] == v[3] - v[2] && r[1] == v[3] - v[1]))) {
            return mShells.get(m)[j];
          }
        }
        throw new IllegalStateException();
      }
      // Subtract the root between the two extremes, moving to a smaller shell.
      m -= spread - 2;
      v[0] += 2;
      v[3] -= 2;
    }
    return Z.ZERO;
  }

  @Override
  public Z next() {
    final int n = mShells.size();
    final Z total = mLeech.next();
    final Z[] moments = new Z[POWERS.length];
    for (int i = 0; i < POWERS.length; ++i) {
      final int degree = Functions.SUM.i(POWERS[i]);
      Z s = total.multiply(GAUSSIAN[i]).multiply(Z.valueOf(2L * n).pow(degree / 2));
      for (int j = 0; j < degree; j += 2) {
        s = s.divide(24 + j);
      }
      moments[i] = s;
    }
    final int limit = Functions.SQRT.i(8L * n);
    for (int x = -limit; x <= limit; ++x) {
      for (int y = -limit; y <= limit; ++y) {
        for (int z = -limit; z <= limit; ++z) {
          final Z c = count(n, x, y, z);
          if (!c.isZero()) {
            for (int i = 0; i < POWERS.length; ++i) {
              final int[] p = POWERS[i];
              moments[i] = moments[i].subtract(c.multiply(Z.valueOf(x).pow(p[0])).multiply(Z.valueOf(y).pow(p[1])).multiply(Z.valueOf(z).pow(p[2])));
            }
          }
        }
      }
    }
    final Z[] row = new Z[REPS.length];
    for (int j = 0; j < REPS.length; ++j) {
      Z s = Z.ZERO;
      for (int i = 0; i < POWERS.length; ++i) {
        s = s.add(moments[i].multiply(INVERSE[j][i]));
      }
      row[j] = s.divide(288);
    }
    mShells.add(row);
    return row[0];
  }
}
