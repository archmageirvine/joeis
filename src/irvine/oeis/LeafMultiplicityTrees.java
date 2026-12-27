package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Series-reduced rooted trees with prescribed multiplicities of leaf colors.
 * @author Gregory Morse
 */
public class LeafMultiplicityTrees extends Sequence1 {

  private final Map<List<Integer>, Z> mTrees = new HashMap<>();
  private final Map<List<Integer>, Z> mLogs = new HashMap<>();
  private final boolean mIdentity;
  private final boolean mHeinz;
  private int mN = 0;

  /**
   * Construct the counter.
   * @param identity require pairwise distinct branches at each root
   * @param heinz use the partition of prime indices instead of summing over partitions
   */
  protected LeafMultiplicityTrees(final boolean identity, final boolean heinz) {
    mIdentity = identity;
    mHeinz = heinz;
  }

  private List<Integer> key(final int[] parts) {
    return Arrays.stream(parts).filter(k -> k != 0).sorted().boxed().collect(Collectors.toList());
  }

  // Proper divisors in the logarithmic derivative of the multiset (or set) of branches.
  private Z proper(final List<Integer> parts, final int n) {
    Z sum = Z.ZERO;
    for (int d = 2; d <= parts.get(0); ++d) {
      final int div = d;
      if (parts.stream().allMatch(k -> k % div == 0)) {
        sum = sum.signedAdd(!mIdentity || (d & 1) != 0, trees(parts.stream().map(k -> k / div).collect(Collectors.toList()), n / d).multiply(n / d));
      }
    }
    return sum;
  }

  private Z split(final List<Integer> parts, final int[] left, final int[] right, final int i, final int n, final int size) {
    if (i == left.length) {
      if (size == 0 || size == n) {
        return Z.ZERO;
      }
      final List<Integer> a = key(left);
      trees(a, size);
      final Z forests = size == n - 1 ? Z.ONE : trees(key(right), n - size).multiply2();
      return mLogs.get(a).multiply(forests);
    }
    // Equal multiplicities need only one representative of each split.
    final int k = parts.get(i);
    int end = i + 1;
    while (end < left.length && parts.get(end) == k) {
      ++end;
    }
    final int min = i > 0 && parts.get(i - 1) == k ? left[i - 1] + 1 : 0;
    Z sum = Z.ZERO;
    for (int j = min; j <= k; ++j) {
      for (int h = i; h < end; ++h) {
        left[h] = j;
        right[h] = k - j;
        if (j != k || h + 1 == end) {
          sum = sum.add(split(parts, left, right, h + 1, n, size + j * (h + 1 - i)).multiply(Binomial.binomial(end - i, h + 1 - i)));
        }
      }
    }
    return sum;
  }

  private Z trees(final List<Integer> parts, final int n) {
    final Z known = mTrees.get(parts);
    if (known != null) {
      return known;
    }
    // Forests are empty, singleton trees, or the children of a non-leaf root.
    // Thus F = 1 + 2T - leaves. Isolate T in the coefficient of x F' = F x (log F)'.
    final Z rest = proper(parts, n);
    final Z count = n == 1 ? Z.ONE : split(parts, new int[parts.size()], new int[parts.size()], 0, n, 0).add(rest).divide(n);
    mTrees.put(parts, count);
    mLogs.put(parts, count.multiply(n).add(rest));
    return count;
  }

  @Override
  public Z next() {
    ++mN;
    if (mHeinz) {
      if (mN == 1) {
        return Z.ZERO;
      }
      final int[] p = HeinzPartitionSequence.partition(mN);
      return trees(key(p), Arrays.stream(p).sum());
    }
    final IntegerPartition partitions = new IntegerPartition(mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = partitions.next()) != null) {
      sum = sum.add(trees(key(p), mN));
    }
    return sum;
  }
}
