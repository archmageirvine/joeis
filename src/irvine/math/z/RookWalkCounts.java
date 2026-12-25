package irvine.math.z;

import java.util.Arrays;

/**
 * Counts of arbitrary positive axial steps and optional equal diagonal steps.
 * @author Gregory Morse
 */
public final class RookWalkCounts {

  private RookWalkCounts() {
  }

  private static Z[] interleavings(final Z[] a, final Z[] b) {
    final Z[] result = new Z[a.length + b.length - 1];
    Arrays.fill(result, Z.ZERO);
    for (int i = 0; i < a.length; ++i) {
      if (!a[i].isZero()) {
        for (int j = 0; j < b.length; ++j) {
          if (!b[j].isZero()) {
            result[i + j] = result[i + j].add(a[i].multiply(b[j]).multiply(Binomial.binomial(i + j, j)));
          }
        }
      }
    }
    return result;
  }

  private static Z[] compositions(final int n) {
    final Z[] result = new Z[n + 1];
    result[0] = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      result[k] = Binomial.binomial(n - 1, k - 1);
    }
    return result;
  }

  private static Z[] axial(final int n, final int dimensions) {
    final Z[] component = compositions(n);
    Z[] result = {Z.ONE};
    for (int k = 0; k < dimensions; ++k) {
      result = interleavings(result, component);
    }
    return result;
  }

  /**
   * Count paths to a point with all coordinates equal.
   * @param n common coordinate
   * @param dimensions number of coordinates
   * @param diagonal whether to allow equal simultaneous positive jumps
   * @return the path count
   */
  public static Z count(final int n, final int dimensions, final boolean diagonal) {
    if (n == 0 || dimensions == 0) {
      return Z.ONE;
    }
    if (dimensions == 1) {
      return Z.ONE.shiftLeft(n - 1);
    }
    Z sum = Z.ZERO;
    // Choose the total diagonal displacement before interleaving step types.
    for (int d = 0; d <= (diagonal ? n : 0); ++d) {
      for (final Z value : interleavings(axial(n - d, dimensions), compositions(d))) {
        sum = sum.add(value);
      }
    }
    return sum;
  }
}
