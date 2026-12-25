package irvine.math.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Plane-partition counts by the area of their first layer.
 * @author Gregory Morse
 */
public final class PlanePartitionLayers {

  private final Map<String, Z> mCache = new HashMap<>();
  private Z[][] mCoefficients = {};

  private static List<Integer> clip(final int[] shape, final int length, final int budget) {
    final List<Integer> result = new ArrayList<>();
    for (int j = 0; j < Math.min(length, budget); ++j) {
      // A cell in row j and column k requires all cells in the northwest rectangle.
      if (shape[j] == 0) {
        break;
      }
      result.add(Math.min(shape[j], budget / (j + 1)));
    }
    return result;
  }

  private Z extensions(final int[] limit, final int len, final int budget) {
    if (budget == 0) {
      return Z.ONE;
    }
    final List<Integer> shape = clip(limit, len, budget);
    if (shape.isEmpty()) {
      return Z.ZERO;
    }
    final String key = budget + ":" + shape;
    Z result = mCache.get(key);
    if (result == null) {
      final int[] rows = shape.stream().mapToInt(Integer::intValue).toArray();
      final int size = Arrays.stream(rows).sum();
      result = size <= budget ? extensions(rows, rows.length, budget - size) : Z.ZERO;
      // Any proper first layer omits at least one removable corner.
      // Intersections of those possibilities omit the corresponding corner subset.
      result = result.add(corners(rows, budget, 0, true));
      mCache.put(key, result);
    }
    return result;
  }

  private Z corners(final int[] rows, final int budget, final int start, final boolean add) {
    Z result = Z.ZERO;
    for (int j = start; j < rows.length; ++j) {
      if (j + 1 == rows.length || rows[j] > rows[j + 1]) {
        --rows[j];
        result = result.signedAdd(add, extensions(rows, rows.length, budget))
          .add(corners(rows, budget, j + 1, !add));
        ++rows[j];
      }
    }
    return result;
  }

  private void ensure(final int n) {
    if (n >= mCoefficients.length) {
      final int top = Math.max(n, mCoefficients.length + 3);
      final Z[][] a = new Z[top + 1][];
      for (int j = 0; j <= top; ++j) {
        if (j < mCoefficients.length) {
          a[j] = mCoefficients[j];
        } else {
          a[j] = new Z[j + 1];
          Arrays.fill(a[j], Z.ZERO);
        }
      }
      a[0][0] = Z.ONE;
      for (int size = 1; size <= top; ++size) {
        final int budget = top - size;
        final int first = Math.max(0, mCoefficients.length - size);
        if (budget <= 1) {
          final Z count = Functions.PARTITIONS.z(size);
          for (int j = first; j <= budget; ++j) {
            a[size + j][size] = count;
          }
          continue;
        }
        final Map<List<Integer>, Long> types = new HashMap<>();
        final IntegerPartition partitions = new IntegerPartition(size);
        int[] p;
        while ((p = partitions.next()) != null) {
          types.merge(clip(p, p.length, budget), 1L, Long::sum);
        }
        for (final Map.Entry<List<Integer>, Long> t : types.entrySet()) {
          final int[] shape = t.getKey().stream().mapToInt(Integer::intValue).toArray();
          for (int j = first; j <= budget; ++j) {
            a[size + j][size] = a[size + j][size].add(extensions(shape, shape.length, j).multiply(t.getValue()));
          }
        }
      }
      mCoefficients = a;
    }
  }

  /**
   * Count plane partitions of a weight by their number of positive entries.
   * @param n weight
   * @param k number of entries
   * @return count
   */
  public Z count(final int n, final int k) {
    if (n < 0 || k < 0 || k > n) {
      return Z.ZERO;
    }
    ensure(n);
    return mCoefficients[n][k];
  }

  /**
   * Assign an independent color to each positive entry.
   * @param n weight
   * @param colors number of colors
   * @return number of colored plane partitions
   */
  public Z colored(final int n, final int colors) {
    ensure(n);
    Z total = Z.ZERO;
    for (int j = n; j >= 0; --j) {
      total = total.multiply(colors).add(mCoefficients[n][j]);
    }
    return total;
  }

  /**
   * Sum the number of positive entries in all plane partitions of a weight.
   * @param n weight
   * @return total number of entries
   */
  public Z totalParts(final int n) {
    ensure(n);
    Z total = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      total = total.add(mCoefficients[n][j].multiply(j));
    }
    return total;
  }
}
