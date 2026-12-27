package irvine.oeis;

import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Finite exceptional sets for partitions into a fixed number of polygonal numbers.
 * @author Gregory Morse
 */
public class FinitePolygonalPartitions extends FiniteSequence {

  // Legendre's bound for four hexagonal numbers. The other finite
  // exceptional sets considered here lie within the same range.
  private static final int LIMIT = 1791;

  /**
   * Construct the sequence.
   * @param offset sequence offset and first integer to test
   * @param sides number of sides
   * @param parts number of summands
   * @param first starting polygonal index
   * @param distinct whether the summands must be distinct
   * @param accept selection on the integer and its partition count
   */
  protected FinitePolygonalPartitions(final int offset, final int sides, final int parts, final int first, final boolean distinct, final BiPredicate<Integer, Integer> accept) {
    super(offset, FINITE, new Z[0]);
    final int[][] ways = new int[parts + 1][LIMIT + 1];
    ways[0][0] = 1;
    for (int k = first; ; ++k) {
      final int p = k + (sides - 2) * k * (k - 1) / 2;
      if (p > LIMIT) {
        break;
      }
      // Descending part count prevents reuse, ascending allows it (including zero).
      for (int j = 1; j <= parts; ++j) {
        final int r = distinct ? parts + 1 - j : j;
        for (int n = p; n <= LIMIT; ++n) {
          ways[r][n] += ways[r - 1][n - p];
        }
      }
    }
    for (int n = offset; n <= LIMIT; ++n) {
      if (accept.test(n, ways[parts][n])) {
        add(Z.valueOf(n));
      }
    }
  }
}
