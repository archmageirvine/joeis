package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A169618 Table with T(n,k) = the number of ways to represent k as the sum of a square and a cube modulo n.
 * @author Gregory Morse
 */
public class A169618 extends Sequence1 {

  private long[] mRow = new long[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final int n = mRow.length + 1;
      mRow = new long[n];
      for (long j = 0; j < n; ++j) {
        final long cube = j * j % n * j % n;
        for (long i = 0; i < n; ++i) {
          ++mRow[(int) ((i * i + cube) % n)];
        }
      }
      mK = 0;
    }
    return Z.valueOf(mRow[mK++]);
  }
}
