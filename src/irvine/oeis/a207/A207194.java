package irvine.oeis.a207;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A207194 Triangular array read by rows. T(n,k) is the number of compositions of the integer k into at most n summands, each of which is at most n, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A207194 extends Sequence0 {

  private int mN = -1;
  private int mK;
  private Z[] mRow = new Z[0];

  private void step() {
    ++mN;
    mK = 0;
    mRow = new Z[mN * mN + 1];
    Arrays.fill(mRow, Z.ZERO);
    mRow[0] = Z.ONE;
    Z[] prev = mRow.clone();
    for (int length = 1; length <= mN; ++length) {
      final Z[] next = new Z[mRow.length];
      next[0] = Z.ZERO;
      for (int k = 1; k < next.length; ++k) {
        next[k] = next[k - 1].add(prev[k - 1]);
        if (k > mN) {
          next[k] = next[k].subtract(prev[k - mN - 1]);
        }
        mRow[k] = mRow[k].add(next[k]);
      }
      prev = next;
    }
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      step();
    }
    return mRow[mK++];
  }
}
