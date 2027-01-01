package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.a002.A002808;

/**
 * A400849 Composite numbers q such that V(q) == 1 (mod q), where V_n = A073817(n).
 * @author Sean A. Irvine
 */
public class A400849 extends A002808 {

  private static final long[][] M = {
    {1, 1, 1, 1},
    {1, 0, 0, 0},
    {0, 1, 0, 0},
    {0, 0, 1, 0}
  };

  private long[][] multiply(final long[][] a, final long[][] b, final long mod) {
    final long[][] c = new long[4][4];
    for (int i = 0; i < 4; ++i) {
      for (int j = 0; j < 4; ++j) {
        for (int k = 0; k < 4; ++k) {
          c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % mod;
        }
      }
    }
    return c;
  }

  private long[][] power(long[][] a, long exp, final long mod) {
    final long[][] result = {
      {1, 0, 0, 0},
      {0, 1, 0, 0},
      {0, 0, 1, 0},
      {0, 0, 0, 1}
    };
    while (exp > 0) {
      if ((exp & 1) != 0) {
        final long[][] t = multiply(result, a, mod);
        for (int i = 0; i < 4; ++i) {
          System.arraycopy(t[i], 0, result[i], 0, 4);
        }
      }
      a = multiply(a, a, mod);
      exp >>= 1;
    }
    return result;
  }

  @Override
  public Z next() {
    while (true) {
      final Z m = super.next();
      final long n = m.longValueExact();
      final long[][] p = power(M, n - 3, n);
      final long res = (7 * p[0][0] + 3 * p[0][1] + p[0][2] + 4 * p[0][3]) % n;
      if (res == 1) {
        return m;
      }
    }
  }
}
