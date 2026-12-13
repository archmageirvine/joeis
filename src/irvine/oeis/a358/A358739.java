package irvine.oeis.a358;

import java.util.Arrays;

import irvine.math.MemoryFunction2;
import irvine.math.group.LinearGroupOrder;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001037;

/**
 * A358739 Triangular array read by rows.  T(n,k) is the number of n X n matrices A over F_2 such that Sum_{phi} nullity(phi(A)) = k where the sum is over all monic irreducible polynomials in F_2[x] that divide the characteristic polynomial of A, n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A358739 extends Sequence1 {
  private final A001037 mIrreducibles = new A001037();
  private int mN = 0;
  private int mK = 0;
  private Q[] mRow;
  private Z mOrder;

  private static Q[][] series(final int n) {
    final Q[][] a = new Q[n + 1][];
    for (int i = 0; i <= n; ++i) {
      a[i] = new Q[i + 1];
      Arrays.fill(a[i], Q.ZERO);
    }
    return a;
  }

  private static Q[][] multiply(final Q[][] a, final Q[][] b) {
    final int n = a.length - 1;
    final Q[][] res = series(n);
    for (int i = 0; i <= n; ++i) {
      for (int j = 0; j <= i; ++j) {
        if (!a[i][j].isZero()) {
          for (int r = 0; i + r <= n; ++r) {
            for (int s = 0; s <= r; ++s) {
              if (!b[r][s].isZero()) {
                res[i + r][j + s] = res[i + r][j + s].add(a[i][j].multiply(b[r][s]));
              }
            }
          }
        }
      }
    }
    return res;
  }

  private static class Nilpotents extends MemoryFunction2<Integer, Z> {
    private final Z mQ;

    Nilpotents(final Z q) {
      mQ = q;
    }

    @Override
    protected Z compute(final Integer m, final Integer k) {
      if (m.equals(k)) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      final Z q = mQ;
      final Z qk = q.pow(k);
      final int r = m - k;
      Z ways = Z.ONE;
      Z total = Z.ZERO;
      // Fix the kernel. A lift of the quotient map must be injective
      // on its kernel into the fixed subspace, and is otherwise arbitrary.
      for (int j = 1; j <= Math.min(r, k); ++j) {
        ways = ways.multiply(qk.subtract(q.pow(j - 1)));
        total = total.add(get(r, j).multiply(ways).multiply(qk.pow(r - j)));
      }
      Z gaussian = Z.ONE;
      for (int i = 1; i <= k; ++i) {
        gaussian = gaussian.multiply(q.pow(m - i + 1).subtract(1)).divide(q.pow(i).subtract(1));
      }
      return total.multiply(gaussian);
    }
  }

  private Q[] row(final int n) {
    Q[][] product = series(n);
    product[0][0] = Q.ONE;
    for (int d = 1; d <= n; ++d) {
      if (d > n / 2) {
        // Such a degree contributes at most one simple primary block.
        final Q[][] local = series(n);
        local[0][0] = Q.ONE;
        local[d][d] = new Q(mIrreducibles.a(d), Z.ONE.shiftLeft(d).subtract(1));
        product = multiply(product, local);
      } else {
        final Z q = Z.ONE.shiftLeft(d);
        final Nilpotents counts = new Nilpotents(q);
        Q[][] local = series(n);
        local[0][0] = Q.ONE;
        for (int m = 1; m <= n / d; ++m) {
          final Z gl = LinearGroupOrder.general(m, q);
          for (int k = 1; k <= m; ++k) {
            local[d * m][d * k] = new Q(counts.get(m, k), gl);
          }
        }
        // One identical factor for each monic irreducible, including x.
        Z power = mIrreducibles.a(d);
        while (!power.isZero()) {
          if (power.isOdd()) {
            product = multiply(product, local);
          }
          power = power.divide2();
          if (!power.isZero()) {
            local = multiply(local, local);
          }
        }
      }
    }
    return product[n];
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mRow = row(++mN);
      mOrder = LinearGroupOrder.general(mN, Z.TWO);
      mK = 1;
    }
    return mRow[mK].multiply(mOrder).toZ();
  }
}
