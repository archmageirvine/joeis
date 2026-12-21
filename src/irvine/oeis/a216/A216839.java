package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A216839 E.g.f.: Sum_{n&gt;=0} log(1 + x*exp(n*x))^n / n!.
 * @author Gregory Morse
 */
public class A216839 extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();

  protected long factor(final long j, final long k, final int r) {
    return j * k;
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = Functions.STIRLING1.z(n, k);
    }
    mRows.add(row);
    Z sum = Z.ZERO;
    for (int j = 0; j <= n; ++j) {
      final Z[] terms = mRows.get(j);
      Z inner = Z.ZERO;
      for (int k = 0; k <= j; ++k) {
        // Advance s(j,k) * (jk)^r from r = n-j to r+1.
        inner = inner.add(terms[k]);
        terms[k] = terms[k].multiply(factor(j, k, n - j));
      }
      sum = sum.add(Binomial.binomial(n, j).multiply(inner));
    }
    return sum;
  }
}
