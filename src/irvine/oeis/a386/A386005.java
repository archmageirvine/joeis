package irvine.oeis.a386;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A386005 Number of stable digits of the integer tetration n^^n (i.e., maximum nonnegative integer m such that n^^n is congruent modulo 10^m to n^^(n + 1)), or -1 if n is a multiple of 10.
 * @author Gregory Morse
 */
public class A386005 extends Sequence2 {

  private int mN = 1;

  /**
   * Count stable digits at height b or b-1 for b not ending in zero.
   * @param b base
   * @param h height
   * @return count of stable digits
   */
  public static long stable(final long b, final long h) {
    // Lift the difference between adjacent towers. At these heights a
    // prime dividing the base never supplies the smaller valuation.
    final Z x = Z.valueOf(b);
    final long twos = (b & 1) == 0 ? Long.MAX_VALUE : Long.numberOfTrailingZeros(b - 1)
      + h * (Long.numberOfTrailingZeros(b - 1) + Long.numberOfTrailingZeros(b + 1) - 1L);
    if (b % 5 == 0) {
      return twos;
    }
    // Delay until the exponent difference is divisible by ord_5(b).
    final int delay;
    if (b % 5 == 1 || b % 4 == 1) {
      delay = 0;
    } else if (b % 5 == 4) {
      delay = (b & 1) == 0 ? 1 : 0;
    } else {
      delay = b % 4 == 2 ? 2 : 1;
    }
    final long fives = Functions.VALUATION.l(b - 1, 5) + Math.max(0, h - delay) * Functions.VALUATION.l(x.pow(4).subtract(1), Z.FIVE);
    return Math.min(twos, fives);
  }

  @Override
  public Z next() {
    ++mN;
    return mN % 10 == 0 ? Z.NEG_ONE : Z.valueOf(stable(mN, mN));
  }
}
