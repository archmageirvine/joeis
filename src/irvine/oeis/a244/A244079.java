package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A244079 Numbers n with the property that it is possible to write the base 2 expansion of n as concat(a_2,b_2), with a_2&gt;0 and b_2&gt;0 such that, converting a_2 and b_2 to base 10 as a and b, we have sigma(a)*sigma(b) = n.
 * @author Gregory Morse
 */
public class A244079 extends Sequence1 {

  private final LongDynamicLongArray mSigma = new LongDynamicLongArray();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      for (long d = 2; d > 0 && d <= mN; d <<= 1) {
        final long b = mN % d;
        if (b != 0) {
          final long s = A244068.value(mSigma, Functions.SIGMA1, b);
          if (mN % s == 0 && A244068.value(mSigma, Functions.SIGMA1, mN / d) == mN / s) {
            return Z.valueOf(mN);
          }
        }
      }
    }
  }
}
