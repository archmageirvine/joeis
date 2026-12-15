package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Binary heaps of length n with labels in a k-element chain.
 * @author Gregory Morse
 */
public class BinaryHeapLabels extends MemoryFunctionInt2<Z> {

  private final Map<Integer, List<Z>> mDifferences = new HashMap<>();

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    if (n == 1) {
      return Z.valueOf(k);
    }
    final int half = Integer.highestOneBit(n) / 2;
    final int left = half - 1 + Math.min(half, n - 2 * half + 1);
    // Either the least label is absent or it is at the root.
    return get(n, k - 1).add(get(left, k).multiply(get(n - 1 - left, k)));
  }

  /**
   * Count heaps in which all k labels occur, by binomial inversion.
   * @param n number of nodes
   * @param k number of labels
   * @return number of heaps
   */
  public Z onto(final int n, final int k) {
    if (k > n) {
      return Z.ZERO;
    }
    // Retain the right edge of the difference table as k increases.
    final List<Z> row = mDifferences.computeIfAbsent(n, key -> new ArrayList<>());
    if (row.size() > k + 1) {
      row.clear();
    }
    while (row.size() <= k) {
      Z d = get(n, row.size());
      for (int j = 0; j < row.size(); ++j) {
        d = d.subtract(row.set(j, d));
      }
      row.add(d);
    }
    return row.get(k);
  }
}
