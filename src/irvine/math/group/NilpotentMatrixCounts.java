package irvine.math.group;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Nilpotent matrix counts obtained from Jordan block sizes over a finite field.
 * @author Gregory Morse
 */
public final class NilpotentMatrixCounts {

  private final int mQ;
  private final Map<Integer, Counts> mCounts = new HashMap<>();

  /**
   * Choose the field.
   * @param q field order
   */
  public NilpotentMatrixCounts(final int q) {
    mQ = q;
  }

  private static final class Counts {
    private final Z[] mRank;
    private final Z[] mIndex;
    private Z mSquares = Z.ZERO;

    Counts(final int n) {
      mRank = new Z[n + 1];
      mIndex = new Z[n + 1];
      Arrays.fill(mRank, Z.ZERO);
      Arrays.fill(mIndex, Z.ZERO);
    }
  }

  static boolean isBinarySquare(final int[] multiplicities, final int length) {
    int height = length;
    for (int j = 1; height > 0; ++j) {
      if ((height & 1) != 0 && multiplicities[j] == 0) {
        return false;
      }
      height -= multiplicities[j];
    }
    return true;
  }

  private Counts build(final int n) {
    final Counts result = new Counts(n);
    if (n == 0) {
      result.mRank[0] = Z.ONE;
      result.mIndex[0] = Z.ONE;
      result.mSquares = Z.ONE;
      return result;
    }
    final Z qn = Z.valueOf(mQ).pow(n);
    Z order = Z.ONE;
    Z qi = Z.ONE;
    for (int i = 0; i < n; ++i) {
      order = order.multiply(qn.subtract(qi));
      qi = qi.multiply(mQ);
    }
    final int[] multiplicities = new int[n + 1];
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] partition;
    while ((partition = partitions.next()) != null) {
      IntegerPartition.toCountForm(partition, multiplicities);
      final Z size = order.divide(GeneralLinearCycleIndex.kung(1, multiplicities, mQ));
      final int rank = n - partition.length;
      final int index = partition[0];
      result.mRank[rank] = result.mRank[rank].add(size);
      result.mIndex[index] = result.mIndex[index].add(size);
      if (mQ == 2 && isBinarySquare(multiplicities, partition.length)) {
        result.mSquares = result.mSquares.add(size);
      }
    }
    return result;
  }

  /**
   * Count nilpotent matrices by rank.
   * @param n matrix dimension
   * @param k rank
   * @return the number of matrices
   */
  public Z rank(final int n, final int k) {
    return mCounts.computeIfAbsent(n, this::build).mRank[k];
  }

  /**
   * Count nilpotent matrices by the size of the largest Jordan block.
   * @param n matrix dimension
   * @param k nilpotency index, or zero for the empty matrix
   * @return the number of matrices
   */
  public Z index(final int n, final int k) {
    return mCounts.computeIfAbsent(n, this::build).mIndex[k];
  }

  /**
   * Count nilpotent matrices over GF(2) that are squares, using the odd-column criterion.
   * @param n matrix dimension
   * @return the number of matrices
   */
  public Z binarySquares(final int n) {
    if (mQ != 2) {
      throw new IllegalStateException("Binary field required");
    }
    return mCounts.computeIfAbsent(n, this::build).mSquares;
  }
}
