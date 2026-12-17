package irvine.oeis.a151;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A151676 Let c(n) = x^(2^n-1)*(1-x^(2^n)), g(n) = 1 + x^(2^n-1) + x^(2^n), h(n) = Product_{i=1..n} g(i); then use g.f. Sum_{n&gt;=1} c(n)/h(n).
 * @author Gregory Morse
 */
public class A151676 extends Sequence0 {

  private final List<List<Z>> mRows = new ArrayList<>();
  private int mN = -1;

  // If F_k starts the sum at k, then g(k)*F_k = c(k) + F_{k+1}.
  private Z coeff(final int k, final int n) {
    final long d = 1L << k;
    if (n < d - 1) {
      return Z.ZERO;
    }
    while (mRows.size() <= k) {
      mRows.add(new ArrayList<>());
    }
    final List<Z> row = mRows.get(k);
    final Z c = n == d - 1 ? Z.ONE : n == 2 * d - 1 ? Z.NEG_ONE : Z.ZERO;
    final int j = (int) (n - 2 * d + 2);
    final Z t = c.add(coeff(k + 1, n)).subtract(j < 0 ? Z.ZERO : row.get(j)).subtract(j <= 0 ? Z.ZERO : row.get(j - 1));
    row.add(t);
    return t;
  }

  @Override
  public Z next() {
    return coeff(1, ++mN);
  }
}
