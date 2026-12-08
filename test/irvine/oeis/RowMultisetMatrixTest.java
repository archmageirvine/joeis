package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.partition.NonnegativeIntegerComposition;
import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Compare the orbit recurrence with literal canonicalization of small matrices.
 * @author Gregory Morse
 */
public class RowMultisetMatrixTest extends TestCase {

  private static String canonical(final int[][] matrix, final int columns, final int base) {
    final Permutation permutations = new Permutation(columns);
    String best = null;
    int[] p;
    while ((p = permutations.next()) != null) {
      final int[] rows = new int[matrix.length];
      for (int i = 0; i < matrix.length; ++i) {
        for (final int j : p) {
          rows[i] = rows[i] * base + matrix[i][j];
        }
      }
      Arrays.sort(rows);
      final String code = Arrays.toString(rows);
      if (best == null || code.compareTo(best) < 0) {
        best = code;
      }
    }
    return best;
  }

  private static void search(final List<int[]> types, final int[][] matrix, final int[] sums, final int base,
                             final int start, final int depth, final Set<String> orbits) {
    if (depth == matrix.length) {
      orbits.add(canonical(matrix, sums.length, base));
      return;
    }
    for (int i = start; i < types.size(); ++i) {
      final int[] row = types.get(i);
      boolean possible = true;
      for (int j = 0; j < sums.length; ++j) {
        possible &= row[j] <= sums[j];
        sums[j] -= row[j];
      }
      if (possible) {
        matrix[depth] = row;
        search(types, matrix, sums, base, i, depth + 1, orbits);
      }
      for (int j = 0; j < sums.length; ++j) {
        sums[j] += row[j];
      }
    }
  }

  private static Z literal(final int n, final int k, final boolean binary) {
    final int columns = binary ? 2 * k : k;
    final int height = binary ? 2 * n : n;
    final int base = binary ? 2 : k + 1;
    final NonnegativeIntegerComposition c = new NonnegativeIntegerComposition(k, columns);
    final List<int[]> types = new ArrayList<>();
    int[] row;
    while ((row = c.next()) != null) {
      if (Arrays.stream(row).allMatch(v -> v < base)) {
        types.add(row);
      }
    }
    final int[] sums = new int[columns];
    Arrays.fill(sums, n);
    final Set<String> orbits = new HashSet<>();
    search(types, new int[height][], sums, base, 0, 0, orbits);
    return Z.valueOf(orbits.size());
  }

  public void testNonnegative() {
    final var exact = RowMultisetMatrix.nonnegative();
    for (int n = 1; n <= 3; ++n) {
      for (int k = 1; k <= 4; ++k) {
        assertEquals(literal(n, k, false), exact.apply(n, k));
      }
    }
  }

  public void testBinary() {
    final var exact = RowMultisetMatrix.binary();
    for (int n = 1; n <= 2; ++n) {
      for (int k = 1; k <= 3; ++k) {
        assertEquals(literal(n, k, true), exact.apply(n, k));
      }
    }
    assertEquals(literal(3, 3, true), exact.apply(3, 3));
  }
}
