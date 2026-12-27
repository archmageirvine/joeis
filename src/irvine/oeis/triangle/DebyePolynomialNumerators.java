package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Coefficients of Debye polynomials scaled by the least common denominator of each row.
 * @author Gregory Morse
 */
public class DebyePolynomialNumerators extends Triangle {

  private final List<Z[]> mRows = new ArrayList<>();
  private Q[] mU = {Q.ONE};
  private final boolean mV;

  /**
   * Choose the Debye family.
   * @param v true for the v polynomials, false for the u polynomials
   */
  protected DebyePolynomialNumerators(final boolean v) {
    mV = v;
    mRows.add(new Z[] {Z.ONE});
  }

  private void appendRow() {
    final int n = mRows.size();
    final Q[] u = new Q[n + 1];
    Arrays.fill(u, Q.ZERO);
    for (int k = 0; k < mU.length; ++k) {
      final long d = n - 1L + 2L * k;
      final long t = 2 * d + 1;
      // Combine the derivative and integral contributions at degrees d+1 and d+3.
      u[k] = u[k].add(mU[k].multiply(t * t).divide(8 * (d + 1)));
      u[k + 1] = u[k + 1].subtract(mU[k].multiply(t * (t + 4)).divide(8 * (d + 3)));
    }
    mU = u;
    final Q[] selected = mV ? u.clone() : u;
    Z scale = Z.ONE;
    for (int k = 0; k <= n; ++k) {
      if (mV) {
        final long d = n + 2L * k;
        selected[k] = selected[k].multiply(-2 * d - 1).divide(2 * d - 1);
      }
      scale = scale.lcm(selected[k].den());
    }
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = selected[k].num().multiply(scale.divide(selected[k].den()));
    }
    mRows.add(row);
  }

  @Override
  public Z compute(final int n, final int k) {
    while (mRows.size() <= n) {
      appendRow();
    }
    return mRows.get(n)[k];
  }
}
