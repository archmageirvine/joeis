package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A281489 Number of partitions of n^2 into distinct odd parts.
 * @author Gregory Morse
 */
public class A281489 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // At -x the generating function is Euler(x) / Euler(x^2).
    ++mN;
    final int weight = Math.multiplyExact(mN, mN);
    Z sum = Z.ZERO;
    for (long k = 0; ; ++k) {
      final long r = weight - k * (3 * k - 1) / 2;
      if (r < 0) {
        return sum;
      }
      final boolean positive = ((k + mN) & 1) == 0;
      if ((r & 1) == 0) {
        sum = sum.signedAdd(positive, Functions.PARTITIONS.z(r / 2));
      }
      if (k > 0 && r >= k && ((r - k) & 1) == 0) {
        sum = sum.signedAdd(positive, Functions.PARTITIONS.z((r - k) / 2));
      }
    }
  }
}
