package irvine.oeis;

/**
 * Distance shells on square and triangular grid tori.
 * @author Gregory Morse
 */
public final class CoordinationTorus {

  private CoordinationTorus() { }

  /**
   * Number of vertices at distance k on a cycle.
   * @param n number of vertices
   * @param k distance
   * @return size of the distance shell
   */
  public static int cycle(final int n, final int k) {
    return k == 0 ? 1 : k > n / 2 ? 0 : 2L * k == n ? 1 : 2;
  }

  /**
   * Count distance shells on the square torus, the product of two cycles.
   * @param n side length
   * @return counts from distance zero onward
   */
  public static long[] square(final int n) {
    final int r = n / 2;
    final long[] counts = new long[2 * r + 1];
    for (int i = 0; i <= r; ++i) {
      for (int j = 0; j <= r; ++j) {
        counts[i + j] += (long) cycle(n, i) * cycle(n, j);
      }
    }
    return counts;
  }

  /**
   * Count distance shells in the quotient of the triangular grid by n times its lattice.
   * @param n side length
   * @return n counts from distance zero, including any trailing zeros
   */
  public static long[] triangular(final int n) {
    final long[] counts = new long[n];
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        long d = n;
        // Outside these shifts a coordinate has magnitude at least n.
        // Centering both coordinates already gives a representative of norm at most n.
        for (int sx = -1; sx <= 1; ++sx) {
          final long x = i + (long) sx * n;
          for (int sy = -1; sy <= 1; ++sy) {
            final long y = j + (long) sy * n;
            d = Math.min(d, Math.max(Math.abs(x + y), Math.max(Math.abs(x), Math.abs(y))));
          }
        }
        ++counts[(int) d];
      }
    }
    return counts;
  }
}
