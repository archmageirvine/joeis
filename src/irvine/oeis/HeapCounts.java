package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Labelings of complete ordered trees in heap order.
 * @author Gregory Morse
 */
public final class HeapCounts {

  private static int[] sizes(final int n, final int k) {
    final int[] size = new int[n];
    for (int i = n - 1; i > 0; --i) {
      size[(i - 1) / k] += ++size[i];
    }
    ++size[0];
    return size;
  }

  /**
   * Product of the nonroot subtree sizes for a heap of n+1 elements.
   * @param n number of nonroot vertices
   * @param k arity
   * @return quotient of n! by the number of heaps
   */
  public static Z quotient(final int n, final int k) {
    final int[] size = sizes(n + 1, k);
    Z prod = Z.ONE;
    for (int i = 1; i <= n / k; ++i) {
      prod = prod.multiply(size[i]);
    }
    return prod;
  }

  /**
   * Count heaps on distinct labels by the tree hook-length formula.
   * @param n size
   * @param k arity
   * @return number of heaps
   */
  public static Z count(final int n, final int k) {
    if (n <= 1) {
      return Z.ONE;
    }
    return k == 0 ? Z.ZERO : Functions.FACTORIAL.z(n - 1).divide(quotient(n - 1, k));
  }

  /**
   * Count heaps on a given number of full levels.
   * @param n levels
   * @param k arity
   * @return number of heaps
   */
  public static Z levels(final int n, final int k) {
    if (k == 0) {
      return count(n, k);
    }
    int size = 0;
    for (int j = 0; j < n; ++j) {
      size = Math.addExact(Math.multiplyExact(size, k), 1);
    }
    return count(size, k);
  }

  private final Map<Integer, List<Integer>> mChildren = new HashMap<>();
  private final Map<List<Integer>, Z> mCache = new HashMap<>();
  private final int mCopies;

  private HeapCounts(final int n, final int k, final int copies) {
    mCopies = copies;
    final int[] sizes = sizes(n, k);
    // Subtrees of equal size are isomorphic, but their positions are distinct.
    for (int i = 0; i < n; ++i) {
      if (!mChildren.containsKey(sizes[i])) {
        final List<Integer> children = new ArrayList<>();
        for (int j = 1; j <= k && k * i + j < n; ++j) {
          children.add(sizes[k * i + j]);
        }
        mChildren.put(sizes[i], children);
      }
    }
  }

  private Z count(final List<Integer> forest) {
    if (forest.isEmpty()) {
      return Z.ONE;
    }
    final Z cached = mCache.get(forest);
    if (cached != null) {
      return cached;
    }
    final Z res = place(forest, mCopies, Integer.MAX_VALUE);
    mCache.put(forest, res);
    return res;
  }

  // Place equal labels in decreasing order of subtree size. Newly exposed
  // children are smaller, so each choice of positions is visited just once.
  private Z place(final List<Integer> forest, final int left, final int below) {
    if (left == 0) {
      return count(forest);
    }
    Z sum = Z.ZERO;
    for (int i = 0; i < forest.size();) {
      final int size = forest.get(i);
      int j = i + 1;
      while (j < forest.size() && forest.get(j) == size) {
        ++j;
      }
      if (size < below) {
        for (int r = 1; r <= Math.min(left, j - i); ++r) {
          final List<Integer> next = new ArrayList<>(forest);
          next.subList(i, i + r).clear();
          for (int h = 0; h < r; ++h) {
            next.addAll(mChildren.get(size));
          }
          Collections.sort(next);
          sum = sum.add(place(next, left - r, size).multiply(Binomial.binomial(j - i, r)));
        }
      }
      i = j;
    }
    return sum;
  }

  /**
   * Count heaps of a multiset with uniform multiplicities.
   * @param n number of distinct labels
   * @param k arity
   * @param copies multiplicity of each label
   * @return number of heaps
   */
  public static Z count(final int n, final int k, final int copies) {
    if (n == 0 || copies == 1) {
      return count(n, k);
    }
    final int size = Math.multiplyExact(n, copies);
    return new HeapCounts(size, k, copies).count(Collections.singletonList(size));
  }
}
