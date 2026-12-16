package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A287325 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of Sum_{j=-inf..inf} (-1)^j*x^(k*j*(j-1)/2 + j^2).
 * @author Gregory Morse
 */
public class A287325 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    long sum = n == 0 ? 1 : 0;
    for (long j = 1; j * j <= n; ++j) {
      final long e = j * j + j * (j - 1) / 2 * k;
      if (e > n) {
        break;
      }
      final int sign = (j & 1) == 0 ? 1 : -1;
      if (e == n) {
        sum += sign;
      }
      if (e + j * k == n) {
        sum += sign;
      }
    }
    return Z.valueOf(sum);
  }
}
