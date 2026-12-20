package irvine.oeis.a269;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.Permutation;

/**
 * A269516 Number of T(n) X T(n) matrices containing the multiset {1, 2, 2, 3, 3, 3, ..., n, n, ..., n} in each row and column, where T(n) = A000217(n).
 * @author Georg Fischer
 */
public class A269516 extends LambdaSequence {

  private static Z count(final List<Z> columns, final int[] row, final Z base, final Map<List<Z>, Z> cache) {
    if (columns.get(columns.size() - 1).isZero()) {
      return Z.ONE;
    }
    final Z known = cache.get(columns);
    if (known != null) {
      return known;
    }
    Z sum = Z.ZERO;
    final Permutation perm = new Permutation(row.clone());
    int[] p;
    outer:
    while ((p = perm.next()) != null) {
      final List<Z> next = new ArrayList<>();
      for (int k = 0; k < p.length; ++k) {
        final Z value = columns.get(k);
        final Z unit = base.pow(p[k]);
        if (value.divide(unit).mod(base).isZero()) {
          continue outer;
        }
        next.add(value.subtract(unit));
      }
      // Column permutations preserve the number of completions.
      Collections.sort(next);
      sum = sum.add(count(next, row, base, cache));
    }
    cache.put(columns, sum);
    return sum;
  }

  /** Construct the sequence. */
  public A269516() {
    super(1, n -> {
      final int[] row = new int[Functions.TRIANGULAR.z(n).intValueExact()];
      final Z base = Z.valueOf(n + 1);
      Z column = Z.ZERO;
      int k = 0;
      // Digit i-1 of a column is the number of copies of i still needed.
      for (int i = 1; i <= n; ++i) {
        column = column.add(base.pow(i - 1).multiply(i));
        for (int j = 0; j < i; ++j) {
          row[k++] = i - 1;
        }
      }
      return count(Collections.nCopies(row.length, column), row, base, new HashMap<>());
    });
  }
}
