package irvine.oeis.a387;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A387082 Triangle T(n,k) read by rows: T(n,k) is the number of partitions of [n] whose set of block sizes equals [k]; n &gt;= 0, 0 &lt;= k &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A387082 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mChoices = new ArrayList<>();
  private Z[] mRow = {};
  private int mK;

  protected Z arrangements(final int size) {
    return Z.ONE;
  }

  protected Z[] nextRow() {
    final int n = mRows.size();
    final int max = n == 0 ? 0 : mRows.get(n - 1).length;
    final Z[] row = new Z[max + (Functions.TRIANGULAR.l(max) == n ? 1 : 0)];
    Arrays.fill(row, Z.ZERO);
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    final Z[] choices = new Z[row.length];
    Z binomial = Z.ONE;
    for (int k = 1; k < row.length; ++k) {
      binomial = binomial.multiply(n - k + 1).divide(k);
      choices[k] = binomial.multiply(arrangements(k));
    }
    mChoices.add(choices);
    for (int k = 1; k < row.length; ++k) {
      // Remove all j blocks of the largest size k. They are unordered among themselves.
      Z ways = Z.ONE;
      for (int j = 1, r = n - k; r >= k * (k - 1) / 2; ++j, r -= k) {
        ways = ways.multiply(mChoices.get(r + k)[k]).divide(j);
        row[k] = row[k].add(ways.multiply(mRows.get(r)[k - 1]));
      }
    }
    mRows.add(row);
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = nextRow();
      mK = 0;
    }
    return mRow[mK++];
  }
}
