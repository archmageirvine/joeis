package irvine.oeis;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts bounded matrices whose rows all have the same sum and whose columns all have the same sum.
 * The two sums need not coincide.
 * @author Gregory Morse
 */
public final class EqualMarginMatrix {

  private interface FixedMarginCounter {
    Z count(int rowSum, int columnSum);
  }

  private EqualMarginMatrix() { }

  /**
   * Count matrices with no prescribed common row or column sum.
   * @param rows number of rows
   * @param columns number of columns
   * @param bound maximum entry
   * @return the number of matrices
   */
  public static Z count(final int rows, final int columns, final int bound) {
    return count(rows, columns, bound, (r, c) -> UniformMarginMatrix.count(rows, columns, r, c, bound));
  }

  private static Z count(final int rows, final int columns, final int bound, final FixedMarginCounter counter) {
    if (rows == 0 || columns == 0) {
      return Z.ONE;
    }
    final int gcd = Functions.GCD.i(rows, columns);
    final long last = (long) gcd * bound;
    Z total = Z.TWO; // The zero matrix and its entrywise complement.
    if (last == 0) {
      return Z.ONE;
    }
    // Balancing the total gives row and column sums t*columns/gcd and t*rows/gcd.
    // Complementation exchanges t and last-t.
    for (long t = 1; t <= last / 2; ++t) {
      final Z count = counter.count(Math.toIntExact(t * (columns / gcd)), Math.toIntExact(t * (rows / gcd)));
      total = total.add(2 * t == last ? count : count.multiply2());
    }
    return total;
  }

  /**
   * Return the equal-margin count as a function of height for matrices with three columns.
   * Each row polynomial retains only its most recent power.
   * @param bound maximum entry
   * @return the indexed counting function
   */
  public static Function<Long, Z> threeColumns(final int bound) {
    final Map<Integer, ThreeColumnMatrix> powers = new HashMap<>();
    return n -> count(Math.toIntExact(n), 3, bound,
      (r, c) -> powers.computeIfAbsent(r, k -> new ThreeColumnMatrix(bound, k)).count(Math.toIntExact(n), c));
  }
}
