package irvine.math.partition;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Iterated multiplicity statistics of integer partitions and multisets.
 * @author Gregory Morse
 */
public final class FrequencyProfiles {

  private FrequencyProfiles() { }

  private static int[] indices(final Z n) {
    return Arrays.stream(PrimeIndexProfiles.parts(n)).mapToInt(Z::intValueExact).toArray();
  }

  private static int[] runs(final int[] sorted) {
    final int[] counts = new int[sorted.length];
    int k = 0;
    for (int j = 0; j < sorted.length;) {
      int end = j + 1;
      while (end < sorted.length && sorted[j] == sorted[end]) {
        ++end;
      }
      counts[k++] = end - j;
      j = end;
    }
    return Arrays.copyOf(counts, k);
  }

  private static int depth(int[] parts) {
    int depth = parts.length == 0 ? 0 : 1;
    while (parts.length > 1) {
      parts = runs(parts);
      Arrays.sort(parts);
      ++depth;
    }
    return depth;
  }

  private static int[] span(int[] parts) {
    final List<Integer> values = new ArrayList<>();
    while (parts.length != 0) {
      for (final int p : parts) {
        values.add(p);
      }
      if (parts.length == 1) {
        break;
      }
      parts = runs(parts);
      Arrays.sort(parts);
    }
    return values.stream().mapToInt(Integer::intValue).sorted().toArray();
  }

  /**
   * Compute the sorted frequency span.
   * @param n Heinz number
   * @return span from initial parts through a singleton
   */
  public static Z[] span(final Z n) {
    return Arrays.stream(span(indices(n))).mapToObj(Z::valueOf).toArray(Z[]::new);
  }

  /**
   * Compute the multiplicity signature of the span.
   * @param n Heinz number
   * @return multiplicities in order of increasing part
   */
  public static Z[] signature(final Z n) {
    return Arrays.stream(runs(span(indices(n)))).mapToObj(Z::valueOf).toArray(Z[]::new);
  }

  /**
   * Compute the adjusted frequency depth.
   * @param n Heinz number
   * @return depth
   */
  public static int depth(final Z n) {
    return depth(indices(n));
  }

  private static void bounds(final int remaining, final int max, final int[] counts, final int len, final int[] best) {
    for (int f = Math.min(max, remaining / (len + 1)); f >= 1; --f) {
      counts[len] = f;
      final int left = remaining - (len + 1) * f;
      final int d = f == 1 && len == 0 ? 1 : 1 + depth(Arrays.copyOf(counts, len + 1));
      best[0] = Math.max(best[0], d);
      if (left == 0 || f == 1) {
        // Put larger multiplicities on smaller parts. A largest singleton
        // can absorb all spare weight without changing the multiplicities.
        best[1] = Math.max(best[1], d);
      }
      bounds(left, f, counts, len + 1, best);
    }
  }

  /**
   * Find the maximum adjusted depth at a given partition weight.
   * @param n partition weight
   * @return maximum depth
   */
  public static int maximum(final int n) {
    final int[] best = new int[2];
    bounds(n, n, new int[n], 0, best);
    if (best[0] == best[1]) {
      return best[0];
    }
    final IntegerPartition partitions = new IntegerPartition(n);
    int max = best[1];
    int[] p;
    while (max < best[0] && (p = partitions.next()) != null) {
      max = Math.max(max, depth(p));
    }
    return max;
  }

  private static boolean normal(final int[] p) {
    for (int j = 1; j < p.length; ++j) {
      if (p[j - 1] - p[j] > 1) {
        return false;
      }
    }
    return p.length == 0 || p[p.length - 1] == 1;
  }

  /**
   * Count partitions by adjusted depth.
   * @param n partition weight
   * @param normalOnly require the support to be an initial interval
   * @return the histogram, indexed from depth zero
   */
  public static Z[] histogram(final int n, final boolean normalOnly) {
    final long[] counts = new long[n + 1];
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      if (!normalOnly || normal(p)) {
        ++counts[depth(p)];
      }
    }
    return Arrays.stream(counts).mapToObj(Z::valueOf).toArray(Z[]::new);
  }

  /**
   * Count normal multisets attaining the greatest adjusted depth.
   * @param n cardinality
   * @return number of normal multisets
   */
  public static Z normalMaxima(final int n) {
    final IntegerPartition partitions = new IntegerPartition(n);
    int best = -1;
    Z result = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      final int d = n <= 1 ? n : 1 + depth(p);
      if (d >= best) {
        if (d > best) {
          result = Z.ZERO;
          best = d;
        }
        Z ways = Functions.FACTORIAL.z(p.length);
        for (final int r : runs(p)) {
          ways = ways.divide(Functions.FACTORIAL.z(r));
        }
        result = result.add(ways);
      }
    }
    return result;
  }
}
