package irvine.oeis.a392;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A392215 Triangular irregular array: T(n,k) is the number of permutations on n letters with k cycles where the cycle type set is [m] for some m.
 * @author Gregory Morse
 */
public class A392215 extends Sequence0 {

  private final List<Z[][]> mCounts = new ArrayList<>();
  private Z[] mRow = {};
  private int mK;

  protected Z arrangements(final int size) {
    return Functions.FACTORIAL.z(size - 1);
  }

  // Count by number of blocks, with consecutive sizes starting at i.
  private Z[] counts(final int n, final int i) {
    final Z[][] cache = mCounts.get(n);
    if (cache[i] == null) {
      final Z[] row = new Z[n / i + 1];
      Arrays.fill(row, Z.ZERO);
      final Z factor = arrangements(i);
      Z ways = Z.ONE;
      for (int j = 1, r = n - i; r >= 0; ++j, r -= i) {
        ways = ways.multiply(Binomial.binomial(r + i, i)).multiply(factor).divide(j);
        if (r == 0) {
          row[j] = row[j].add(ways);
        } else if (r > i) {
          final Z[] rest = counts(r, i + 1);
          for (int k = 1; k < rest.length; ++k) {
            if (!rest[k].isZero()) {
              row[j + k] = row[j + k].add(ways.multiply(rest[k]));
            }
          }
        }
      }
      cache[i] = row;
    }
    return cache[i];
  }

  protected Z[] nextRow() {
    final int n = mCounts.size();
    mCounts.add(new Z[n + 1][]);
    return n == 0 ? new Z[] {Z.ONE} : counts(n, 1);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = nextRow();
      mK = 0;
      while (Functions.TRIANGULAR.l(mK) < mRow.length - 1) {
        ++mK;
      }
    }
    return mRow[mK++];
  }
}
