package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangular arrays with equal or neighboring 2 by 2 block statistics.
 * The block statistics are linear combinations of the sorted entries.
 * @author Gregory Morse
 */
public class RankedBlockArray extends UpperLeftTriangle {

  private final int mAlphabet;
  private final boolean mAdjacent;
  private final int mMinimum;
  private final int mLower;
  private final int mUpper;
  private final int mMaximum;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Define the rectangle array starting with the 2 by 2 square.
   * @param alphabet number of nonnegative values
   * @param adjacent if true, require neighboring scores to differ by one
   * @param minimum coefficient of the minimum
   * @param lower coefficient of the lower median
   * @param upper coefficient of the upper median
   * @param maximum coefficient of the maximum
   */
  public RankedBlockArray(final int alphabet, final boolean adjacent,
                          final int minimum, final int lower, final int upper, final int maximum) {
    super(1, 1, 1, -1);
    mAlphabet = alphabet;
    mAdjacent = adjacent;
    mMinimum = minimum;
    mLower = lower;
    mUpper = upper;
    mMaximum = maximum;
    hasRAM(true);
  }

  private MemorySequence strip(final int width) {
    if (!mAdjacent && mLower == 0 && mUpper == 0 && (mMinimum != 0) != (mMaximum != 0)) {
      // Complementing the entries takes a common minimum to a common maximum.
      return MemorySequence.cache(1, new EqualMaximumBlockSequence(width, mAlphabet));
    }
    return MemorySequence.cache(1, mAdjacent
      ? new AdjacentRankedBlockSequence(width, mAlphabet, mMinimum, mLower, mUpper, mMaximum)
      : new EqualRankedBlockSequence(width, mAlphabet, mMinimum, mLower, mUpper, mMaximum));
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    // Both rules are invariant under transposing the rectangle.
    return mStrips.computeIfAbsent(Math.min(i, j) + 1, this::strip).a(Math.max(i, j));
  }
}
