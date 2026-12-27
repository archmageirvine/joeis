package irvine.oeis.a054;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A054528 Triangle T(n,k) giving number of codewords with k runs in Varshamov-Tenengolts code VT_0(n) of length n (n &gt;= 1, 1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A054528 extends AbstractSequence {

  private final int mColumn;
  private int mN;
  private int mK;
  private Z[] mRow;

  A054528(final int column) {
    super(Math.max(1, column));
    mColumn = column;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A054528() {
    this(0);
  }

  private Z[] row(final int n, final int k) {
    // Track runs, checksum modulo n+1 and final bit.
    final Z[][] zero = new Z[k + 1][n + 1];
    final Z[][] one = new Z[k + 1][n + 1];
    for (int j = 0; j <= k; ++j) {
      Arrays.fill(zero[j], Z.ZERO);
      Arrays.fill(one[j], Z.ZERO);
    }
    zero[1][0] = Z.ONE;
    one[1][1] = Z.ONE;
    for (int i = 2; i <= n; ++i) {
      for (int j = Math.min(i, k); j >= 1; --j) {
        final Z[] next = new Z[n + 1];
        for (int r = 0; r <= n; ++r) {
          zero[j][r] = zero[j][r].add(one[j - 1][r]);
          next[(r + i) % (n + 1)] = one[j][r].add(zero[j - 1][r]);
        }
        one[j] = next;
      }
    }
    final Z[] res = new Z[k + 1];
    for (int j = 1; j <= k; ++j) {
      res[j] = zero[j][0].add(one[j][0]);
    }
    return res;
  }

  @Override
  public Z next() {
    if (mColumn != 0) {
      return row(++mN, mColumn)[mColumn];
    }
    if (++mK > mN) {
      ++mN;
      mRow = row(mN, mN);
      mK = 1;
    }
    return mRow[mK];
  }
}
