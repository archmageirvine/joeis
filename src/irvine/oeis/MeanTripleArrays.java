package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Arrays in which every or no consecutive triple can be arranged in arithmetic progression.
 * @author Gregory Morse
 */
public class MeanTripleArrays extends Sequence1 {

  private final List<Z[][]> mTables = new ArrayList<>();
  private final boolean mAvoid;
  private final int mWindows;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param avoid exclude arithmetic progressions
   * @param windows number of triples, or zero to read the table by antidiagonals
   */
  protected MeanTripleArrays(final boolean avoid, final int windows) {
    mAvoid = avoid;
    mWindows = windows;
  }

  private Z[][] initial(final int size) {
    final Z[][] a = new Z[size][size];
    for (final Z[] row : a) {
      Arrays.fill(row, Z.ONE);
    }
    return a;
  }

  private Z[][] step(final Z[][] a) {
    final int size = a.length;
    final Z[][] b = new Z[size][size];
    for (int i = 0; i < size; ++i) {
      Z sum = Z.ZERO;
      if (mAvoid) {
        for (final Z count : a[i]) {
          sum = sum.add(count);
        }
      }
      for (int j = 0; j < size; ++j) {
        // Prepend j to a word starting with i. The three possible third
        // letters coincide precisely when i = j.
        Z progressions = Z.ZERO;
        if (((i + j) & 1) == 0) {
          progressions = a[i][(i + j) / 2];
        }
        if (i != j) {
          if (2 * i >= j && 2 * i - j < size) {
            progressions = progressions.add(a[i][2 * i - j]);
          }
          if (2 * j >= i && 2 * j - i < size) {
            progressions = progressions.add(a[i][2 * j - i]);
          }
        }
        b[j][i] = mAvoid ? sum.subtract(progressions) : progressions;
      }
    }
    return b;
  }

  @Override
  public Z next() {
    Z[][] a;
    if (mWindows == 0) {
      if (--mK < 0) {
        mK = mN++;
        mTables.add(initial(mN + 1));
      }
      a = step(mTables.get(mK));
      mTables.set(mK, a);
    } else {
      a = initial(++mN + 1);
      for (int k = 0; k < mWindows; ++k) {
        a = step(a);
      }
    }
    Z sum = Z.ZERO;
    for (final Z[] row : a) {
      for (final Z count : row) {
        sum = sum.add(count);
      }
    }
    return sum;
  }
}
