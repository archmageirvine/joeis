package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Weight distributions of binary codes from the Hoffman-Singleton and Higman-Sims graphs.
 * @author Gregory Morse
 */
public class GraphCodeWeightDistribution extends FiniteSequence {

  private static void edge(final Z[] graph, final int i, final int j) {
    graph[i] = graph[i].setBit(j);
    graph[j] = graph[j].setBit(i);
  }

  private static void cocliques(final Z[] graph, final List<Long> sets, final long chosen, final long available, final int left) {
    if (left == 0) {
      // The 100 maximum cocliques split into two families of 50.
      if (sets.isEmpty() || Long.bitCount(chosen & sets.get(0)) % 5 == 0) {
        sets.add(chosen);
      }
      return;
    }
    long mask = available;
    while (Long.bitCount(mask) >= left) {
      final int i = Long.numberOfTrailingZeros(mask);
      mask &= mask - 1;
      cocliques(graph, sets, chosen | (1L << i), mask & ~graph[i].longValue(), left - 1);
    }
  }

  private static Z[] graph(final int length) {
    final Z[] rows = new Z[length];
    Arrays.fill(rows, Z.ZERO);
    // Five pentagons and five pentagrams, with a matching between each pair.
    for (int i = 0; i < 5; ++i) {
      for (int j = 0; j < 5; ++j) {
        edge(rows, 5 * i + j, 5 * i + (j + 1) % 5);
        edge(rows, 25 + 5 * i + j, 25 + 5 * i + (j + 2) % 5);
        for (int k = 0; k < 5; ++k) {
          edge(rows, 5 * i + j, 25 + 5 * k + (i * k + j) % 5);
        }
      }
    }
    if (length == 100) {
      final List<Long> sets = new ArrayList<>();
      cocliques(rows, sets, 0, (1L << 50) - 1, 15);
      for (int i = 0; i < 50; ++i) {
        final long s = sets.get(i);
        for (int j = 0; j < 50; ++j) {
          if ((s & (1L << j)) != 0) {
            edge(rows, i + 50, j);
          }
          if (j < i && (s & sets.get(j)) == 0) {
            edge(rows, i + 50, j + 50);
          }
        }
      }
    }
    return rows;
  }

  private static Z[] distribution(final int length, final int dimension, final int distance, final int step) {
    final Z[] rows = graph(length);
    final int rank = Math.min(dimension, length - dimension);
    if (rank == 21 || (length == 100 && (distance == 32 || distance == 8))) {
      // Even sums of rows, extended in length 100 by the first half's indicator.
      for (int k = 1; k < length; ++k) {
        rows[k] = rows[k].xor(rows[0]);
      }
      rows[0] = length == 100 ? Z.ONE.shiftLeft(50).subtract(1) : Z.ZERO;
    }
    final Z[] pivots = new Z[length];
    final long[] lo = new long[rank];
    final long[] hi = new long[rank];
    int size = 0;
    for (final Z row : rows) {
      Z v = row;
      while (!v.isZero()) {
        final int k = v.bitLength() - 1;
        if (pivots[k] == null) {
          pivots[k] = v;
          lo[size] = v.longValue();
          hi[size++] = v.shiftRight(64).longValue();
          break;
        }
        v = v.xor(pivots[k]);
      }
    }
    if (size != rank) {
      throw new IllegalStateException();
    }
    // Visit the span in Gray order, toggling one basis vector at a time.
    final long[] counts = new long[length + 1];
    counts[0] = 1;
    long low = 0;
    long high = 0;
    for (int i = 1; i < 1 << rank; ++i) {
      final int k = Integer.numberOfTrailingZeros(i);
      low ^= lo[k];
      high ^= hi[k];
      ++counts[Long.bitCount(low) + Long.bitCount(high)];
    }
    final Z[] weights = Arrays.stream(counts).mapToObj(Z::valueOf).toArray(Z[]::new);
    final Z[] spectrum = rank == dimension ? weights : BinaryBchWeightDistribution.macWilliams(weights, rank);
    final Z[] result = new Z[length / step + 1];
    for (int k = 0; k < result.length; ++k) {
      result[k] = spectrum[k * step];
    }
    return result;
  }

  /**
   * Construct the distribution.
   * @param length code length
   * @param dimension code dimension
   * @param distance minimum distance
   * @param step weight increment
   */
  protected GraphCodeWeightDistribution(final int length, final int dimension, final int distance, final int step) {
    super(0, FINITE, distribution(length, dimension, distance, step));
  }
}
