package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.matrix.SparseModularKernel;
import irvine.math.matrix.SparseModularKernel.Generator;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Tests for sparse modular kernels and equality-mask images.
 * @author Gregory Morse
 */
public class NeighborSumImageCountTest extends TestCase {

  private long brute(final int rows, final int cols, final Directions dirs, final int modulus) {
    final int[] x = new int[rows * cols];
    final Set<Integer> masks = new HashSet<>();
    while (true) {
      int mask = 0;
      for (int i = 0; i < x.length; ++i) {
        int diff = x[i];
        for (int j = 0; j < x.length; ++j) {
          final int dr = j / cols - i / cols;
          final int dc = j % cols - i % cols;
          if (Math.abs(dr) <= 1 && Math.abs(dc) <= 1 && dirs.includes(dr, dc)) {
            diff -= x[j];
          }
        }
        if (diff % modulus == 0) {
          mask |= 1 << i;
        }
      }
      masks.add(mask);
      int j = 0;
      while (j < x.length && ++x[j] == modulus) {
        x[j++] = 0;
      }
      if (j == x.length) {
        return masks.size();
      }
    }
  }

  public void testImages() {
    for (final Directions dirs : Directions.values()) {
      for (int q = 3; q <= 4; ++q) {
        for (int r = 1; r <= 3; ++r) {
          for (int c = 1; c <= 3; ++c) {
            if (r * c <= 6) {
              assertEquals(Z.valueOf(brute(r, c, dirs, q)), NeighborSumImageCount.count(r, c, dirs, q));
            }
          }
        }
      }
    }
  }

  public void testKernel() {
    final Map<Integer, Integer> first = new HashMap<>();
    first.put(0, 3);
    first.put(1, 2);
    final Map<Integer, Integer> second = new HashMap<>();
    second.put(0, 2);
    second.put(2, 2);
    final List<Map<Integer, Integer>> matrix = new ArrayList<>();
    matrix.add(first);
    matrix.add(second);
    matrix.add(Collections.singletonMap(3, 2));
    final List<Generator> generators = SparseModularKernel.kernel(4, 4, matrix);
    int size = 1;
    for (final Generator g : generators) {
      size *= g.order();
      for (final Map<Integer, Integer> row : matrix) {
        int sum = 0;
        for (final Map.Entry<Integer, Integer> e : row.entrySet()) {
          sum += e.getValue() * g.entry(e.getKey());
        }
        assertEquals(0, sum % g.order());
      }
    }
    assertEquals(16, size);
  }
}
