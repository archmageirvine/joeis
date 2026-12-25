package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts permutations with marked and unmarked types of cycles.
 * @author Gregory Morse
 */
public class MarkedCycleTriangle extends AbstractSequence {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z> mMarkedWays = new ArrayList<>();
  private final List<Z> mUnmarkedWays = new ArrayList<>();
  private final IntFunction<Z> mMarked;
  private final IntFunction<Z> mTotal;
  private final IntUnaryOperator mWeight;
  private final IntUnaryOperator mWidth;
  private final int mStep;
  private int mN = 0;
  private int mK = -1;

  /**
   * Create a triangle by accumulating a statistic on the marked cycles.
   * @param offset sequence offset
   * @param step use rows with this number of additional labels
   * @param width maximum statistic for a row of the given size
   * @param weight contribution of a marked cycle of the given size
   * @param marked number of marked cycles on a fixed set of labels
   * @param total number of allowed cycles on a fixed set of labels
   */
  protected MarkedCycleTriangle(final int offset, final int step, final IntUnaryOperator width, final IntUnaryOperator weight,
                                final IntFunction<Z> marked, final IntFunction<Z> total) {
    super(offset);
    mStep = step;
    mWidth = width;
    mWeight = weight;
    mMarked = marked;
    mTotal = total;
    mRows.add(new Z[] {Z.ONE});
  }

  /**
   * Create a triangle by counting marked cycles in unrestricted permutations.
   * @param offset sequence offset
   * @param width maximum number of marks for the given row
   * @param marked number of marked cycles on a fixed set of labels
   */
  protected MarkedCycleTriangle(final int offset, final IntUnaryOperator width, final IntFunction<Z> marked) {
    this(offset, 1, width, n -> 1, marked, n -> Functions.FACTORIAL.z(n - 1));
  }

  private static void apply(final Z[] row, final Z[] previous, final int shift, final Z factor) {
    if (!factor.isZero()) {
      for (int k = 0; k < previous.length && k + shift < row.length; ++k) {
        if (!previous[k].isZero()) {
          row[k + shift] = row[k + shift].add(factor.multiply(previous[k]));
        }
      }
    }
  }

  private void append() {
    final int n = mRows.size();
    final Z[] row = new Z[mWidth.applyAsInt(n) + 1];
    Arrays.fill(row, Z.ZERO);
    final Z marked = mMarked.apply(n);
    mMarkedWays.add(marked);
    mUnmarkedWays.add(mTotal.apply(n).subtract(marked));
    Z choices = Z.ONE;
    for (int size = 1; size <= n; ++size) {
      final Z[] rest = mRows.get(n - size);
      apply(row, rest, 0, mUnmarkedWays.get(size - 1).multiply(choices));
      apply(row, rest, mWeight.applyAsInt(size), mMarkedWays.get(size - 1).multiply(choices));
      if (size < n) {
        choices = choices.multiply(n - size).divide(size);
      }
    }
    mRows.add(row);
  }

  @Override
  public Z next() {
    if (++mK > mWidth.applyAsInt(mN)) {
      mN += mStep;
      mK = 0;
    }
    while (mRows.size() <= mN) {
      append();
    }
    return mRows.get(mN)[mK];
  }
}
