package irvine.oeis.a055;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055340 Triangle read by rows: number of mobiles (circular rooted trees) with n nodes and k leaves.
 * @author Sean A. Irvine
 */
public class A055340 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final ArrayList<Polynomial<Z>> mRows = new ArrayList<>();
  private final ArrayList<Polynomial<Z>> mLog = new ArrayList<>();

  // L = x*A'/(1-A), with row 1 at index 0 in both lists.
  static Polynomial<Z> logRow(final ArrayList<Polynomial<Z>> rows, final ArrayList<Polynomial<Z>> log) {
    final int n = log.size() + 1;
    Polynomial<Z> t = RING.multiply(rows.get(n - 1), Z.valueOf(n));
    for (int j = 1; j < n; ++j) {
      t = RING.add(t, RING.multiply(rows.get(j - 1), log.get(n - j - 1)));
    }
    return t;
  }

  static Polynomial<Z> cycles(final ArrayList<Polynomial<Z>> log, final boolean asymmetric) {
    final int n = log.size();
    Polynomial<Z> sum = RING.zero();
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        final Z weight = asymmetric ? Functions.MOBIUS.z(d) : Functions.PHI.z(d);
        sum = RING.add(sum, RING.multiply(log.get(n / d - 1).substitutePower(d), weight));
      }
    }
    final Polynomial<Z> row = RING.empty();
    for (final Z c : sum) {
      row.add(c.divide(n));
    }
    return row;
  }

  private int mN = 1;
  private int mM = 0;

  {
    mRows.add(Polynomial.create(0, 1));
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      mLog.add(logRow(mRows, mLog));
      mRows.add(cycles(mLog, false));
      ++mN;
      mM = 1;
    }
    return mRows.get(mN - 1).coeff(mM);
  }
}
