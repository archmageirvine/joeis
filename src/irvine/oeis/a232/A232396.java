package irvine.oeis.a232;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A232396 Triangular array read by rows: T(n,k) is the number of compositions of n with no two consecutive identical parts that have exactly k parts = 1, n&gt;=0, 0&lt;=k&lt;=ceiling(n/3).
 * @author Gregory Morse
 */
public class A232396 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > (mN + 2) / 3) {
      ++mN;
      mK = 0;
      final Z[] row = new Z[(mN + 2) / 3 + 1];
      Arrays.fill(row, Z.ZERO);
      // C = 1 + x*y + (1+x*y)*C*Sum_{d>=2} x^d/(1+x^d).
      if (mN <= 1) {
        row[mN] = Z.ONE;
      }
      for (int d = 2; d <= mN; ++d) {
        boolean add = true;
        for (int n = mN - d; n >= 0; n -= d) {
          for (int shift = 0; shift <= Math.min(1, n); ++shift) {
            final Z[] prev = mRows.get(n - shift);
            for (int j = 0; j < prev.length; ++j) {
              row[j + shift] = add ? row[j + shift].add(prev[j]) : row[j + shift].subtract(prev[j]);
            }
          }
          add = !add;
        }
      }
      mRows.add(row);
    }
    return mRows.get(mN)[mK];
  }
}
