package irvine.math.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.Comparators;
import irvine.math.z.Z;

/**
 * Kostka numbers and column sums.
 * @author Gregory Morse
 */
public class Kostka {

  private final Map<String, Z> mCache = new HashMap<>();

  // Remove a horizontal strip with the largest letter. The remaining
  // row lengths interlace the original row lengths.
  private static Z strip(final int[] shape, final int[] weight, final int k, final int i, final int left) {
    if (left == 0) {
      return k == 1 ? Z.ONE : strip(shape, weight, k - 1, 0, weight[k - 2]);
    }
    if (i == shape.length || left > shape[i]) {
      return Z.ZERO;
    }
    final int old = shape[i];
    final int min = i + 1 == shape.length ? 0 : shape[i + 1];
    Z sum = Z.ZERO;
    for (int j = 0; j <= Math.min(left, old - min); ++j) {
      shape[i] = old - j;
      sum = sum.add(strip(shape, weight, k, i + 1, left - j));
    }
    shape[i] = old;
    return sum;
  }

  /**
   * Distribute the multinomial coefficients of the partitions of n over
   * standard tableau shapes, with constant content on each column.
   * @param n number of cells
   * @return the triangular distribution read by rows
   */
  public static List<Z> distribution(final int n) {
    if (n == 0) {
      return List.of(Z.ONE);
    }
    final List<int[]> parts = new ArrayList<>();
    final IntegerPartition ip = new IntegerPartition(n);
    int[] p;
    while ((p = ip.next()) != null) {
      parts.add(p);
    }
    parts.sort(Comparators.ABRAHAM_STEGUN);
    final List<Z> result = new ArrayList<>();
    for (int i = 0; i < parts.size(); ++i) {
      for (int j = 0; j <= i; ++j) {
        final int[] shape = parts.get(i - j).clone();
        final int[] weight = parts.get(parts.size() - 1 - j);
        final Z f = IntegerPartition.numStandardYoungTableaux(shape);
        result.add(f.multiply(strip(shape, weight, weight.length, 0, weight[weight.length - 1])));
      }
    }
    return result;
  }

  // The unspent part of the last row sum goes on the diagonal.
  private Z fill(final int[] p, final int i, final int left) {
    if (i < 0 || left == 0) {
      return columnSum(p);
    }
    final int old = p[i];
    Z sum = Z.ZERO;
    for (int j = 0; j <= Math.min(old, left); ++j) {
      p[i] = old - j;
      sum = sum.add(fill(p, i - 1, left - j));
    }
    p[i] = old;
    return sum;
  }

  /**
   * By symmetric RSK the column sum counts symmetric nonnegative integer
   * matrices with the specified row sums.
   * @param weight content
   * @return sum over the shapes
   */
  public Z columnSum(final int[] weight) {
    final int[] p = weight.clone();
    Arrays.sort(p);
    int i = 0;
    while (i < p.length && p[i] == 0) {
      ++i;
    }
    if (p.length - i <= 1) {
      return Z.ONE;
    }
    final String key = Arrays.toString(p);
    Z result = mCache.get(key);
    if (result == null) {
      result = fill(Arrays.copyOfRange(p, i + 1, p.length), p.length - i - 2, p[i]);
      mCache.put(key, result);
    }
    return result;
  }
}
