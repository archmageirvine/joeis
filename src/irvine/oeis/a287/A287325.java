package irvine.oeis.a287;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A287325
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
