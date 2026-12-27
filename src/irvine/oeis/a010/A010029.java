package irvine.oeis.a010;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A010029 Irregular triangle read by rows: T(n,k) (n&gt;=1, 0 &lt;= k &lt;= floor(n/2)) = number of permutations of 1..n with exactly floor(n/2) - k runs of consecutive pairs up.
 * @author Sean A. Irvine
 */
public class A010029 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> ONE_MINUS_Y = RING.oneMinusXToTheN(1);
  private Polynomial<Z> mRow;
  private int mN = 0;
  private int mM = 0;

  // Extract [x^n] Sum k! F^k, where (1-(1-y)x^2) F equals
  // x-(1-y)x^2 for upward runs, or x-(1-y)(2x^2-x^3) for both directions.
  static Polynomial<Z> row(final int n, final boolean both) {
    List<Polynomial<Z>> power = new ArrayList<>(Collections.nCopies(n + 1, RING.zero()));
    power.set(0, RING.one());
    Polynomial<Z> sum = RING.zero();
    Z f = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final List<Polynomial<Z>> next = new ArrayList<>(Collections.nCopies(n + 1, RING.zero()));
      next.set(k, RING.one());
      for (int j = k + 1; j <= n; ++j) {
        Polynomial<Z> t = RING.subtract(next.get(j - 2), power.get(j - 2));
        if (both) {
          t = RING.subtract(t, power.get(j - 2));
          if (j >= 3) {
            t = RING.add(t, power.get(j - 3));
          }
        }
        next.set(j, RING.add(power.get(j - 1), RING.multiply(ONE_MINUS_Y, t)));
      }
      power = next;
      f = f.multiply(k);
      sum = RING.add(sum, RING.multiply(power.get(n), f));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (--mM < 0) {
      ++mN;
      mM = mN / 2;
      mRow = row(mN, false);
    }
    return mRow.coeff(mM);
  }
}
