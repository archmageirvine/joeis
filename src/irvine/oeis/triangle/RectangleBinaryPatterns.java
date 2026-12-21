package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Subsets of the cells of a rectangle modulo its two axis reflections.
 * @author Gregory Morse
 */
public final class RectangleBinaryPatterns {

  private RectangleBinaryPatterns() { }

  private static Z fixed(final long cells, final long singles, final long chosen) {
    final long pairs = (cells - singles) / 2;
    Z result = Z.ZERO;
    for (long j = Math.max(0, (chosen - singles + 1) / 2); j <= Math.min(pairs, chosen / 2); ++j) {
      result = result.add(Binomial.binomial(pairs, j).multiply(Binomial.binomial(singles, chosen - 2 * j)));
    }
    return result;
  }

  /**
   * Count orbits of subsets of the stated size.
   * @param n number of rows
   * @param w number of columns
   * @param k number of selected cells
   * @return the number of orbits
   */
  public static Z count(final long n, final long w, final long k) {
    final long cells = Math.multiplyExact(n, w);
    if (k < 0 || k > cells) {
      return Z.ZERO;
    }
    final long chosen = Math.min(k, cells - k);
    return Binomial.binomial(cells, chosen)
      .add(fixed(cells, (n & 1) * w, chosen))
      .add(fixed(cells, (w & 1) * n, chosen))
      .add(fixed(cells, n & w & 1, chosen))
      .divide(4);
  }
}
