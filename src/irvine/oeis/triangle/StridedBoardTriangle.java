package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts tilings whose comb teeth lie on a common residue class of the board.
 * @author Gregory Morse
 */
public class StridedBoardTriangle extends BoundedLambdaTable {

  /**
   * Choose the tooth spacing, number of teeth, and boundary condition.
   * @param step distance between consecutive teeth
   * @param teeth number of teeth (two for circular fences)
   * @param circular true for circular fences
   */
  protected StridedBoardTriangle(final int step, final int teeth, final boolean circular) {
    super(0, 0, 1, 0, n -> n, (n, k) -> count(n, k, step, teeth, circular));
  }

  private static Z lane(final int length, final int teeth, final int tiles, final boolean circular) {
    final long total = length - (teeth - 1L) * tiles;
    final Z linear = Binomial.binomial(total, tiles);
    return circular && tiles > 0 ? linear.multiply(length).divide(total) : linear;
  }

  private static Z count(final int n, final int k, final int step, final int teeth, final boolean circular) {
    if (k == 0) {
      return circular && n == 0 ? Z.ONE.shiftLeft(step) : Z.ONE;
    }
    final long length = n + (teeth - 1L) * k;
    final int count = circular ? (int) Functions.GCD.l(length, step) : step;
    final int small = Math.toIntExact(length / count);
    final int largeCount = (int) (length % count);
    Z[] values = new Z[k + 1];
    Arrays.fill(values, Z.ZERO);
    values[0] = Z.ONE;
    int capacity = 0;
    for (int r = 0; r < count; ++r) {
      final int len = small + (r < largeCount ? 1 : 0);
      final int max = Math.min(k, len / teeth);
      final Z[] next = new Z[k + 1];
      Arrays.fill(next, Z.ZERO);
      for (int j = 0; j <= max; ++j) {
        final Z term = lane(len, teeth, j, circular);
        for (int i = 0; i <= capacity && i + j <= k; ++i) {
          next[i + j] = next[i + j].add(values[i].multiply(term));
        }
      }
      capacity = Math.min(k, capacity + max);
      values = next;
    }
    return values[k];
  }
}
