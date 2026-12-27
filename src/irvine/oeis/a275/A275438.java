package irvine.oeis.a275;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A275438 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {1,2} having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A275438 extends Sequence0 {

  private final IntPredicate mAllowed;
  private final int mWidth;
  private final List<Z[]> mRows = new ArrayList<>();
  private int mK = 0;

  /**
   * Construct the triangle for a given set of parts.
   * @param allowed allowed positive parts
   * @param width minimum sum of two different allowed parts
   */
  protected A275438(final IntPredicate allowed, final int width) {
    mAllowed = allowed;
    mWidth = width;
  }

  /** Construct the sequence. */
  public A275438() {
    this(k -> k <= 2, 3);
  }

  private void step() {
    final int n = mRows.size();
    final Z[] row = new Z[n / mWidth + 1];
    java.util.Arrays.fill(row, Z.ZERO);
    if (n == 0 || mAllowed.test(n)) {
      row[0] = Z.ONE;
    }
    // Enclose a shorter composition in an ordered pair of allowed parts.
    for (int s = 2; s <= n; ++s) {
      final Z[] inner = mRows.get(n - s);
      int unequal = 0;
      for (int i = 1; 2 * i < s; ++i) {
        if (mAllowed.test(i) && mAllowed.test(s - i)) {
          unequal += 2;
        }
      }
      final boolean equal = (s & 1) == 0 && mAllowed.test(s / 2);
      for (int k = 0; k < inner.length; ++k) {
        if (equal) {
          row[k] = row[k].add(inner[k]);
        }
        if (unequal != 0) {
          row[k + 1] = row[k + 1].add(inner[k].multiply(unequal));
        }
      }
    }
    mRows.add(row);
    mK = 0;
  }

  @Override
  public Z next() {
    if (mRows.isEmpty() || mK == mRows.get(mRows.size() - 1).length) {
      step();
    }
    return mRows.get(mRows.size() - 1)[mK++];
  }
}
