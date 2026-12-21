package irvine.oeis.triangle;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Rectangular tilings up to translations on the periodic axes and a group of reflections.
 * @author Gregory Morse
 */
public class ReflectedTilings extends LambdaArray {

  /** Boundary conditions. */
  protected enum Surface {
    GRID, CYLINDER, TORUS
  }

  /** Subgroups of the two commuting reflections. */
  protected enum Symmetry {
    NONE(1), HORIZONTAL(3), VERTICAL(5), ROTATION(9), BOTH(15);

    private final int mMask;

    Symmetry(final int mask) {
      mMask = mask;
    }

    private boolean contains(final int op) {
      return (mMask & (1 << op)) != 0;
    }
  }

  // Cycle lengths of a shifted reflection or a translation on one axis.
  private static int[] cycles(final int n, final int shift, final boolean reflect) {
    if (!reflect) {
      final int g = Functions.GCD.i(n, shift);
      return new int[] {n / g, g};
    }
    final int fixed = (n & 1) != 0 ? 1 : 2 * (shift & 1);
    return new int[] {1, fixed, 2, (n - fixed) / 2};
  }

  private static long orbits(final int[] rows, final int[] cols, final boolean flips) {
    long count = 0;
    for (int i = 0; i < rows.length; i += 2) {
      for (int j = 0; j < cols.length; j += 2) {
        final long pairs = (long) rows[i + 1] * cols[j + 1];
        // A pair of cycles gives gcd many orbits of length lcm.
        // A change of tile orientation is impossible on an odd orbit.
        if (flips && pairs != 0 && (rows[i] & cols[j] & 1) != 0) {
          return -1;
        }
        count += pairs * Functions.GCD.i(rows[i], cols[j]);
      }
    }
    return count;
  }

  private static Z count(final int n, final int k, final Surface surface, final Symmetry group, final Symmetry fixed) {
    final int height = surface == Surface.GRID ? 1 : n;
    final int width = surface == Surface.TORUS ? k : 1;
    final int bits = group == Symmetry.BOTH && fixed == Symmetry.NONE ? 2 : 1;
    Z sum = Z.ZERO;
    for (int op = 0; op < 4; ++op) {
      if (group.contains(op)) {
        for (int r = 0; r < height; ++r) {
          final int[] rows = cycles(n, r, (op & 1) != 0);
          for (int c = 0; c < width; ++c) {
            final long t = orbits(rows, cycles(k, c, (op & 2) != 0), !fixed.contains(op));
            if (t >= 0) {
              sum = sum.add(Z.ONE.shiftLeft(bits * t));
            }
          }
        }
      }
    }
    return sum.divide((long) height * width * Integer.bitCount(group.mMask));
  }

  /**
   * Construct the array.
   * @param surface boundary conditions
   * @param group allowed symmetries
   * @param fixed symmetries preserving the tile orientation
   */
  protected ReflectedTilings(final Surface surface, final Symmetry group, final Symmetry fixed) {
    super(1, 1, 1, -1, (n, k) -> count(n, k, surface, group, fixed));
  }
}
