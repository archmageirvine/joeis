package irvine.oeis.base;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Enumerates binary-index sets subject to a restriction preserved by deleting the least index.
 * @author Gregory Morse
 */
public class BinaryIndexSubsets extends AbstractSequence {

  /** Available restrictions on the indices in decreasing order. */
  protected enum Type {
    /** Equal consecutive gaps. */
    PROGRESSION,
    /** Mutually distinct consecutive gaps. */
    DISTINCT_GAPS,
    /** Increasing gaps when read in increasing index order. */
    INCREASING_GAPS,
    /** Decreasing gaps when read in increasing index order. */
    DECREASING_GAPS,
    /** All indices prime. */
    PRIME,
    /** All indices powers of three. */
    POWER_OF_THREE,
    /** All indices squarefree. */
    SQUAREFREE,
    /** The product of the indices is squarefree. */
    SQUAREFREE_PRODUCT,
    /** All nonunit indices are powers of the same prime. */
    PRIME_POWER_PRODUCT
  }

  private final Type mType;
  private final Map<Integer, Integer> mLabels = new HashMap<>();
  private boolean mEmpty;
  private Z mValue = Z.ZERO;
  private int mHighest = 0;
  private int mSize = 0;
  private int[] mIndices = new int[8];
  private int[] mCandidate = new int[8];

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param type restriction
   * @param empty whether to include the empty set
   */
  protected BinaryIndexSubsets(final int offset, final Type type, final boolean empty) {
    super(offset);
    mType = type;
    mEmpty = empty;
  }

  private static boolean powerOfThree(int n) {
    while (n % 3 == 0) {
      n /= 3;
    }
    return n == 1;
  }

  private static int primeBase(final int n) {
    if (n == 1) {
      return 1;
    }
    final int p = Functions.LPF.i(n);
    return p == Functions.GPF.i(n) ? p : 0;
  }

  private boolean accept(final int k) {
    switch (mType) {
      case PRIME:
        return mLabels.computeIfAbsent(k, n -> n > 1 && Functions.LPF.i(n) == n ? 1 : 0) != 0;
      case POWER_OF_THREE:
        return powerOfThree(k);
      case SQUAREFREE:
        return mLabels.computeIfAbsent(k, Functions.MOBIUS::i) != 0;
      case SQUAREFREE_PRODUCT:
        if (mLabels.computeIfAbsent(k, Functions.MOBIUS::i) == 0) {
          return false;
        }
        for (int j = 0; j < mSize; ++j) {
          if (Functions.GCD.i(k, mIndices[j]) != 1) {
            return false;
          }
        }
        return true;
      case PRIME_POWER_PRODUCT:
        final int p = mLabels.computeIfAbsent(k, BinaryIndexSubsets::primeBase);
        return p != 0 && (mSize == 0 || p == 1 || p == mLabels.get(mIndices[0]));
      default:
        if (mSize < 2) {
          return true;
        }
        final int gap = mIndices[mSize - 1] - k;
        final int preceding = mIndices[mSize - 2] - mIndices[mSize - 1];
        switch (mType) {
          case PROGRESSION:
            return gap == preceding;
          case INCREASING_GAPS:
            return gap < preceding;
          case DECREASING_GAPS:
            return gap > preceding;
          default:
            for (int j = 1; j < mSize; ++j) {
              if (mIndices[j - 1] - mIndices[j] == gap) {
                return false;
              }
            }
            return true;
        }
    }
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ZERO;
    }
    while (true) {
      final int k;
      if (mSize == 0) {
        k = ++mHighest;
      } else {
        k = mCandidate[mSize - 1]++;
        if (k == mIndices[mSize - 1]) {
          mValue = mValue.clearBit(mIndices[--mSize] - 1);
          continue;
        }
      }
      if (accept(k)) {
        if (mSize == mIndices.length) {
          mIndices = Arrays.copyOf(mIndices, 2 * mSize);
          mCandidate = Arrays.copyOf(mCandidate, 2 * mSize);
        }
        mIndices[mSize] = k;
        mCandidate[mSize++] = 1;
        mValue = mValue.setBit(k - 1);
        return mValue;
      }
    }
  }
}
