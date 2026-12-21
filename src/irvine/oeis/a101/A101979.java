package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A101979 Antidiagonal sums of A101309, which is the matrix logarithm of A047999 (Pascal's triangle mod 2).
 * @author Gregory Morse
 */
public class A101979 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    // On the antidiagonal, n = 2*k + 2^j with bit j of k clear.
    for (long bit = 1; bit > 0 && bit <= mN; bit <<= 1) {
      final long twice = mN - bit;
      if ((twice & 1) == 0 && ((twice / 2) & bit) == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
