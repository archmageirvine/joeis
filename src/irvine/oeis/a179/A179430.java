package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A179430 Triangular matrix T where column 0 of T^m equals C(m*3^(n-1), n) at row n for n&gt;=0, m&gt;=0.
 * @author Gregory Morse
 */
public class A179430 extends Sequence0 {

  private final List<Z[]> mBasis = new ArrayList<>();
  private Z[] mRow = new Z[0];
  private int mK;

  protected Z polynomial(final int n, final int x) {
    return n == 0 ? Z.ONE : Binomial.binomial(Z.THREE.pow(n - 1).multiply(x), Z.valueOf(n));
  }

  protected Q scale(final int n, final int k) {
    return Q.ONE;
  }

  protected Z[] nextRow() {
    final int n = mBasis.size();
    final Z[] basis = new Z[n + 1];
    // Newton coefficients are the leading forward differences.
    for (int j = 0; j <= n; ++j) {
      basis[j] = polynomial(n, j);
    }
    for (int i = 0; i < n; ++i) {
      for (int j = n; j > i; --j) {
        basis[j] = basis[j].subtract(basis[j - 1]);
      }
    }
    mBasis.add(basis);
    // Translate by one via Pascal's identity, then solve in the original basis.
    final Q[] v = new Q[n + 1];
    for (int j = 0; j <= n; ++j) {
      v[j] = new Q(j < n ? basis[j].add(basis[j + 1]) : basis[j]);
    }
    final Z[] row = new Z[n + 1];
    for (int k = n; k >= 0; --k) {
      final Z[] b = mBasis.get(k);
      final Q c = v[k].divide(b[k]);
      for (int j = 0; j < k; ++j) {
        v[j] = v[j].subtract(c.multiply(b[j]));
      }
      final Q entry = c.multiply(scale(n, k));
      if (!entry.den().isOne()) {
        throw new ArithmeticException();
      }
      row[k] = entry.num();
    }
    return row;
  }

  protected Z nextColumn(final int k) {
    Z[] row;
    do {
      row = nextRow();
    } while (row.length <= k);
    return row[k];
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = nextRow();
      mK = 0;
    }
    return mRow[mK++];
  }
}
