package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A060492 Triangle T(n,k) of k-block ordered tricoverings of an unlabeled n-set (n &gt;= 3, k = 4..2n).
 * @author Sean A. Irvine
 */
public class A060492 extends Sequence3 {

  private final List<Z[]> mH = new ArrayList<>();
  private final List<Z[]> mE = new ArrayList<>();
  private int mN = 2;
  private int mM = 4;

  // After Andrew Howroyd. Exponential coefficients in x, ordinary in y.
  // H = Sum x^k/k! * (1-y)^(-binomial(k,3)) * exp(-x^2/(2*(1-y)^k)).
  private Z[] h(final int n) {
    final Z[] row = new Z[2 * mN + 1];
    for (int m = 0; m < row.length; ++m) {
      Z sum = Z.ZERO;
      Z ways = Z.ONE;
      for (int j = 0; 2 * j <= m; ++j) {
        final long k = m - 2L * j;
        final long r = k * (k - 1) * (k - 2) / 6 + k * j;
        Z c = Z.ONE;
        for (int i = 1; i <= n; ++i) {
          c = c.multiply(r + i - 1).divide(i);
        }
        sum = sum.signedAdd((j & 1) == 0, c.multiply(ways));
        ways = ways.multiply(k * (k - 1)).divide(2L * (j + 1));
      }
      row[m] = sum;
    }
    return row;
  }

  // Differential recurrence for E = exp(-x+x^2/2+x^3*y/(3*(1-y))).
  private Z[] e(final int n) {
    final Z[] row = new Z[2 * mN + 1];
    row[0] = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k < row.length; ++k) {
      Z c = row[k - 1].negate();
      if (k >= 2) {
        c = c.add(row[k - 2].multiply(k - 1));
      }
      if (k >= 3) {
        for (final Z[] prior : mE) {
          c = c.add(prior[k - 3].multiply((long) (k - 1) * (k - 2)));
        }
      }
      row[k] = c;
    }
    return row;
  }

  @Override
  public Z next() {
    if (++mM > 2 * mN) {
      ++mN;
      mM = 4;
      mH.clear();
      mE.clear();
      for (int i = 0; i <= mN; ++i) {
        mH.add(h(i));
        mE.add(e(i));
      }
    }
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 0; k <= mM; ++k) {
      Z coeff = Z.ZERO;
      for (int i = 0; i <= mN; ++i) {
        coeff = coeff.add(mH.get(i)[k].multiply(mE.get(mN - i)[mM - k]));
      }
      sum = sum.add(coeff.multiply(choose));
      choose = choose.multiply(mM - k).divide(k + 1);
    }
    return sum;
  }
}
