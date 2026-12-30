package irvine.oeis.a098;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A098979 Triangle read by rows: counts Motzkin paths by length of final descent.
 * @author Gregory Morse
 */
public class A098979 extends Sequence0 {

  private final List<Z[]> mPrefixes = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  private Z count(final int n, final int h) {
    return h < 0 || h > n ? Z.ZERO : mPrefixes.get(n)[h];
  }

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
      final Z[] row = new Z[mN + 1];
      for (int j = 0; j <= mN; ++j) {
        row[j] = mN == 0 ? Z.ONE : count(mN - 1, j).add(count(mN - 1, j - 1)).add(count(mN - 1, j + 1));
      }
      mPrefixes.add(row);
    }
    return count(mN - mK, mK).subtract(count(mN - mK - 1, mK + 1));
  }
}
