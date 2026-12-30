package irvine.oeis.a238;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A238861 Compositions with superdiagonal growth: number of compositions (p0, p1, p2, ...) of n with pi - p0 &gt;= i.
 * @author Gregory Morse
 */
public class A238861 extends Sequence0 {

  private int mN = -1;
  private final List<Z[]> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    // At length k remove the staircase. The first part's excess
    // occurs k times; the other k-1 excesses are independent.
    ++mN;
    Z sum = Z.ONE;
    for (int k = 2; k * (k + 1L) / 2 <= mN; ++k) {
      final int r = mN - (int) (k * (k + 1L) / 2);
      if (r == 0) {
        mTerms.add(new Z[k]);
      }
      final Z[] row = mTerms.get(k - 2);
      final Z term = Binomial.binomial(r + k - 2, k - 2).add(r < k ? Z.ZERO : row[r % k]);
      row[r % k] = term;
      sum = sum.add(term);
    }
    return sum;
  }
}
