package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A337853 a(n) is the number of partitions of n as the sum of two Niven numbers.
 * @author Gregory Morse
 */
public class A337853 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (long k = 1; k <= mN / 2; ++k) {
      if (k % Functions.DIGIT_SUM.l(k) == 0 && (mN - k) % Functions.DIGIT_SUM.l(mN - k) == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
