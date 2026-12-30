package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Partitions of a multiset with equal multiplicities by number of blocks.
 * @author Gregory Morse
 */
public class MultisetBlockTriangle extends BaseTriangle {

  private final int mCopies;
  private final boolean mSets;
  private final List<Map<Z, Z>> mWeights = new ArrayList<>();

  /**
   * Construct the triangle.
   * @param copies number of copies of each symbol
   * @param sets whether a block can contain at most one copy of each symbol
   */
  protected MultisetBlockTriangle(final int copies, final boolean sets) {
    super(sets ? 1 : 0, sets ? 1 : 0, sets ? copies : 1, n -> sets ? copies * n + 1 : Math.max(1, copies * n));
    mCopies = copies;
    mSets = sets;
  }

  // A fixed assignment of one symbol gives the same multiplicity to every
  // block in a cycle. Group permutations by the number of such assignments.
  private Map<Z, Z> weights(final int k) {
    final Map<Z, Z> weights = new HashMap<>();
    final IntegerPartition partitions = new IntegerPartition(k);
    int[] p;
    while ((p = partitions.next()) != null) {
      final Z[] counts = new Z[mCopies + 1];
      Arrays.fill(counts, Z.ZERO);
      counts[0] = Z.ONE;
      for (final int length : p) {
        for (int j = length; j <= mCopies; ++j) {
          final int i = mSets ? mCopies - j + length : j;
          counts[i] = counts[i].add(counts[i - length]);
        }
      }
      if (!counts[mCopies].isZero()) {
        weights.merge(counts[mCopies], IntegerPartition.permCount(p), Z::add);
      }
    }
    return weights;
  }

  private Z atMost(final int n, final int k) {
    if (k == 0 || (mSets && k < mCopies)) {
      return Z.ZERO;
    }
    while (mWeights.size() < k) {
      mWeights.add(weights(mWeights.size() + 1));
    }
    Z sum = Z.ZERO;
    for (final Map.Entry<Z, Z> e : mWeights.get(k - 1).entrySet()) {
      sum = sum.add(e.getValue().multiply(e.getKey().pow(n)));
    }
    return sum.divide(Functions.FACTORIAL.z(k));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Burnside counts partitions with empty blocks allowed. Remove those
    // with an empty block by subtracting the count with one fewer block.
    return n == 0 ? Z.ONE : atMost(n, k).subtract(atMost(n, k - 1));
  }
}
