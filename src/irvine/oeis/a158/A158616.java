package irvine.oeis.a158;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A158616 Table of expansion coefficients [x^m] of the Rayleigh polynomial of index 2n.
 * @author Sean A. Irvine
 */
public class A158616 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mIndex = 0;
  private int mN = 0;

  private static Polynomial<Z> row(final List<Polynomial<Z>> rows, final int n, final int degree) {
    if (rows.isEmpty()) {
      rows.add(RING.zero());
      rows.add(RING.one());
    }
    while (rows.size() <= n) {
      final int r = rows.size();
      Polynomial<Z> sum = RING.zero();
      for (int k = 1; k <= r / 2; ++k) {
        Polynomial<Z> term = RING.multiply(rows.get(k), rows.get(r - k), degree);
        // Cancel the Rayleigh denominators. Only factors with a carry remain.
        for (int j = 2; j < r; ++j) {
          if (k % j > r % j) {
            term = RING.multiply(term, Polynomial.create(j, 1), degree);
          }
        }
        sum = RING.add(sum, 2 * k == r ? term : RING.multiply(term, Z.TWO));
      }
      rows.add(sum);
    }
    return rows.get(n);
  }

  /**
   * Construct a Rayleigh polynomial expanded to given degree.
   * @param n index over 2
   * @param degree degree of polynomial to retain
   * @return polynomial
   */
  public static Polynomial<Q> phi2n(final int n, final int degree) {
    final Polynomial<Q> p = new PolynomialRing<>(Rationals.SINGLETON).empty();
    for (final Z c : row(new ArrayList<>(), n, degree)) {
      p.add(new Q(c));
    }
    return p;
  }

  @Override
  public Z next() {
    if (mRows.isEmpty() || mIndex > mRows.get(mN).degree()) {
      row(mRows, ++mN, Integer.MAX_VALUE);
      mIndex = 0;
    }
    return mRows.get(mN).coeff(mIndex++);
  }
}
