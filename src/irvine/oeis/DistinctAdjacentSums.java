package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts permutations with distinct sums of consecutive pairs.
 * @author Gregory Morse
 */
public class DistinctAdjacentSums extends Sequence1 {
  private static final class Edge {
    private final int mLeft;
    private final int mRight;

    private Edge(final int left, final int right) {
      mLeft = left;
      mRight = right;
    }
  }

  private static final class Counter {
    private final int[] mDegree;
    private final int[] mParent;
    private final Z[] mFactorials;
    private final List<List<Edge>> mColors;

    private Counter(final int size, final List<List<Edge>> colors) {
      mDegree = new int[size];
      mParent = new int[size];
      for (int k = 0; k < size; ++k) {
        mParent[k] = k;
      }
      mFactorials = new Z[size + 1];
      for (int k = 0; k <= size; ++k) {
        mFactorials[k] = Functions.FACTORIAL.z(k);
      }
      mColors = colors;
    }

    private int root(final int v) {
      int u = v;
      while (u != mParent[u]) {
        u = mParent[u];
      }
      return u;
    }

    private Z count(final int color, final int blocks, final int paths) {
      return color == mColors.size()
        ? mFactorials[blocks].shiftLeft(paths) // Orient each nontrivial path after contraction.
        : choose(color, 0, 0, blocks, paths);
    }

    private Z choose(final int color, final int start, final int used, final int blocks, final int paths) {
      final List<Edge> edges = mColors.get(color);
      // 1_{t<=1} = sum_j binomial(t,j) w_j, with w_0=1 and w_j=(-1)^(j-1)(j-1).
      final int coefficient = (used & 1) == 0 ? 1 - used : used - 1;
      Z total = coefficient == 0 ? Z.ZERO : count(color + 1, blocks, paths).multiply(coefficient);
      for (int k = start; k < edges.size(); ++k) {
        final Edge edge = edges.get(k);
        final int left = edge.mLeft;
        final int right = edge.mRight;
        if (mDegree[left] == 2 || mDegree[right] == 2) {
          continue;
        }
        final int u = root(left);
        final int v = root(right);
        if (u == v) {
          continue; // Required edges must form disjoint paths.
        }
        final int newPaths = paths + 1 - mDegree[left] - mDegree[right];
        mParent[u] = v;
        ++mDegree[left];
        ++mDegree[right];
        total = total.add(choose(color, k + 1, used + 1, blocks - 1, newPaths));
        --mDegree[left];
        --mDegree[right];
        mParent[u] = u;
      }
      return total;
    }
  }

  private final IntFunction<Z> mValues;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param values entries of the multiset, starting at index zero
   */
  public DistinctAdjacentSums(final IntFunction<Z> values) {
    mValues = values;
  }

  @Override
  public Z next() {
    final Z[] weights = new Z[++mN];
    for (int k = 0; k < weights.length; ++k) {
      weights[k] = mValues.apply(k);
    }
    final Map<Z, List<Edge>> bySum = new TreeMap<>();
    for (int u = 0; u < weights.length; ++u) {
      for (int v = u + 1; v < weights.length; ++v) {
        bySum.computeIfAbsent(weights[u].add(weights[v]), key -> new ArrayList<>()).add(new Edge(u, v));
      }
    }
    final List<List<Edge>> collisions = new ArrayList<>();
    for (final List<Edge> edges : bySum.values()) {
      if (edges.size() > 1) {
        collisions.add(edges);
      }
    }
    collisions.sort(Comparator.comparingInt(List::size));

    // The path count is for labelled positions. Equal entries may be
    // permuted freely within their own classes without changing any sum.
    Arrays.sort(weights);
    Z multiplicity = Z.ONE;
    for (int k = 0; k < weights.length;) {
      int end = k + 1;
      while (end < weights.length && weights[end].equals(weights[k])) {
        ++end;
      }
      multiplicity = multiplicity.multiply(Functions.FACTORIAL.z(end - k));
      k = end;
    }
    return new Counter(mN, collisions).count(0, mN, 0).divide(multiplicity);
  }
}
