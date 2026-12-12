package irvine.math.graph;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Graph realization tests for integer partitions and prime signatures.
 * @author Gregory Morse
 */
public final class GraphicalPartition {

  /** Allowed realizations. */
  public enum Kind {
    /** A simple graph. */
    SIMPLE,
    /** A connected simple graph. */
    CONNECTED_SIMPLE,
    /** A loopless multigraph. */
    MULTI,
    /** A connected loopless multigraph. */
    CONNECTED_MULTI,
    /** A graph allowing one loop at each vertex, but no parallel edges. */
    LOOPS,
    /** Even degree sum, but no simple graph. */
    NON_SIMPLE,
    /** Even degree sum, but no loopless multigraph. */
    NON_MULTI,
    /** Even degree sum, but no graph with loops. */
    NON_LOOPS,
    /** A multigraph, but no simple graph. */
    MULTI_NOT_SIMPLE
  }

  private GraphicalPartition() {
  }

  // The Erdos-Gallai inequalities; the prefix below each threshold grows monotonically.
  private static boolean graphical(final int[] sorted) {
    final int n = sorted.length;
    final long[] prefix = new long[n + 1];
    for (int j = 0; j < n; ++j) {
      prefix[j + 1] = prefix[j] + sorted[j];
    }
    int lo = 0;
    for (int k = 1; k <= n; ++k) {
      final int rest = n - k;
      while (lo < rest && sorted[lo] < k) {
        ++lo;
      }
      final int small = Math.min(lo, rest);
      if (prefix[n] - prefix[rest] > (long) k * (k - 1 + rest - small) + prefix[small]) {
        return false;
      }
    }
    return true;
  }

  private static boolean withLoops(final int[] sorted) {
    final int[] degrees = sorted.clone();
    for (int k = sorted.length; k >= 0; --k) {
      final int[] residual = degrees.clone();
      Arrays.sort(residual);
      if (graphical(residual)) {
        return true;
      }
      if (k == 0 || sorted[k - 1] < 2) {
        return false;
      }
      // For a fixed number of loops, reducing the largest original degrees
      // produces a sequence majorized by every other choice. Graphic
      // sequences are closed under these balancing transfers.
      degrees[k - 1] -= 2;
    }
    return false;
  }

  /**
   * Test a degree multiset without modifying it.
   * @param degrees nonnegative degrees
   * @param kind required realization
   * @return whether the realization test passes
   */
  public static boolean matches(final int[] degrees, final Kind kind) {
    final int[] sorted = degrees.clone();
    Arrays.sort(sorted);
    long sum = 0;
    for (final int d : sorted) {
      sum += d;
    }
    if ((sum & 1) != 0) {
      return false;
    }
    final int n = sorted.length;
    final boolean multi = n == 0 || 2L * sorted[n - 1] <= sum;
    // If disconnected with at least n-1 edges and positive degrees,
    // switch a cycle edge and an edge of a different component to join them.
    final boolean connected = n == 0 || (sorted[0] > 0 && sum >= 2L * (n - 1));
    switch (kind) {
      case SIMPLE:
        return graphical(sorted);
      case CONNECTED_SIMPLE:
        return connected && graphical(sorted);
      case MULTI:
        return multi;
      case CONNECTED_MULTI:
        return connected && multi;
      case LOOPS:
        return withLoops(sorted);
      case NON_SIMPLE:
        return !graphical(sorted);
      case NON_MULTI:
        return !multi;
      case NON_LOOPS:
        return !withLoops(sorted);
      case MULTI_NOT_SIMPLE:
        return multi && !graphical(sorted);
      default:
        throw new UnsupportedOperationException();
    }
  }

  /**
   * Use a number's prime indices as vertex degrees.
   * @param n Heinz number
   * @param kind required realization
   * @return whether the realization test passes
   */
  public static boolean heinz(final Z n, final Kind kind) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] degrees = new int[Math.toIntExact(fs.bigOmega())];
    int start = 0;
    for (final Z p : fs.toZArray()) {
      final int end = start + fs.getExponent(p);
      Arrays.fill(degrees, start, end, Functions.PRIME_PI.i(p));
      start = end;
    }
    return matches(degrees, kind);
  }

  /**
   * Test whether the multiplicities of the distinct factors realize a graph.
   * @param n positive integer
   * @param kind required realization
   * @return whether the realization test passes
   */
  public static boolean signature(final Z n, final Kind kind) {
    final FactorSequence fs = Jaguar.factor(n);
    return matches(Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray(), kind);
  }

  /**
   * Test whether a partition can be decomposed into pairs of the given graph type.
   * @param parts positive parts of the partition
   * @param kind required realization
   * @return whether the realization test passes
   */
  public static boolean pairedParts(final int[] parts, final Kind kind) {
    if ((parts.length & 1) != 0) {
      return false;
    }
    final int[] multiplicities = new int[Arrays.stream(parts).max().orElse(0) + 1];
    for (final int p : parts) {
      ++multiplicities[p];
    }
    return matches(multiplicities, kind);
  }
}
