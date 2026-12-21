package irvine.oeis.a136;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A136467 Triangle T, read by rows, where column 0 of T^m equals C(m*2^(n-1), n) as n=0,1,2,3,..., for all m.
 * @author Gregory Morse
 */
public class A136467 extends CompletedRowTriangle {

  private final List<Z[]> mBasis = new ArrayList<>();

  @Override
  protected Z[] computeRow(final int n) {
    // Express f_n(x) = binomial(2^(n-1)*x,n) in the basis binomial(x,k).
    final Z[] diff = new Z[n + 1];
    for (int j = 0; j <= n; ++j) {
      diff[j] = n == 0 ? Z.ONE : Binomial.binomial(Z.valueOf(j).shiftLeft(n - 1), n);
    }
    for (int k = 0; k < n; ++k) {
      for (int j = n; j > k; --j) {
        diff[j] = diff[j].subtract(diff[j - 1]);
      }
    }
    mBasis.add(diff);
    // Expand f_n(x+1) in the f_k(x) by back substitution.
    final Z[] row = diff.clone();
    for (int k = 0; k < n; ++k) {
      row[k] = row[k].add(diff[k + 1]);
    }
    for (int k = n; k >= 0; --k) {
      final Z[] basis = mBasis.get(k);
      row[k] = row[k].divide(basis[k]);
      for (int j = 0; j < k; ++j) {
        row[j] = row[j].subtract(row[k].multiply(basis[j]));
      }
    }
    return row;
  }
}
