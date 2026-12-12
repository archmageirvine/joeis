package irvine.oeis;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Words with equal multiplicities avoiding a strictly increasing subsequence.
 * @author Gregory Morse
 */
public class MultisetMonotonePattern extends Sequence0 {

  private static final class Shape {
    private final int[] mRows;
    private final int mHash;

    private Shape(final int[] rows) {
      mRows = rows.clone();
      mHash = Arrays.hashCode(rows);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof Shape && Arrays.equals(mRows, ((Shape) obj).mRows);
    }
  }

  private final int mMultiplicity;
  private final int[] mRows;
  private Map<Shape, Z> mStandard;
  private Map<Shape, Z> mSemistandard;
  private boolean mEmpty = true;

  /**
   * Construct the sequence, using successively larger alphabets.
   * @param multiplicity copies of each letter
   * @param length length of the forbidden strictly increasing subsequence
   */
  public MultisetMonotonePattern(final int multiplicity, final int length) {
    if (multiplicity < 1 || length < 2) {
      throw new IllegalArgumentException();
    }
    mMultiplicity = multiplicity;
    mRows = new int[length - 1];
    mStandard = Collections.singletonMap(new Shape(mRows), Z.ONE);
    mSemistandard = mStandard;
  }

  private void append(final int[] old, final int row, final int left, final Z count, final Map<Shape, Z> out) {
    final int max = row == 0 ? left : Math.min(left, old[row - 1] - old[row]);
    if (row + 1 == mRows.length) {
      if (left <= max) {
        mRows[row] = old[row] + left;
        out.merge(new Shape(mRows), count, Z::add);
      }
    } else {
      for (int j = 0; j <= max; ++j) {
        mRows[row] = old[row] + j;
        append(old, row + 1, left - j, count, out);
      }
    }
  }

  private Map<Shape, Z> strips(final Map<Shape, Z> input, final int size) {
    final Map<Shape, Z> out = new HashMap<>(input.size());
    for (final Map.Entry<Shape, Z> entry : input.entrySet()) {
      append(entry.getKey().mRows, 0, size, entry.getValue(), out);
    }
    return out;
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    // Reverse the alphabet and apply RSK. The row bound now forbids
    // the corresponding strictly decreasing subsequence. In a
    // column-strict tableau equal letters form a horizontal strip.
    mSemistandard = strips(mSemistandard, mMultiplicity);
    for (int j = 0; j < mMultiplicity; ++j) {
      mStandard = strips(mStandard, 1);
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Shape, Z> entry : mSemistandard.entrySet()) {
      total = total.add(entry.getValue().multiply(mStandard.get(entry.getKey())));
    }
    return total;
  }
}
