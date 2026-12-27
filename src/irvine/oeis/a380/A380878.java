package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A380878 Numbers k such that k*(k+1) shares no decimal digits with k or k+1.
 * @author Gregory Morse
 */
public class A380878 extends Sequence1 {

  // The largest n for which n*(n+1) fits in a signed long.
  private static final long LONG_LIMIT = 3037000499L;
  private long mN = 0;
  private Z mLarge = Z.valueOf(LONG_LIMIT);

  @Override
  public Z next() {
    while (mN < LONG_LIMIT) {
      final long n = ++mN;
      final long product = n * (n + 1);
      final int mask = Functions.SYNDROME.i(n) | Functions.SYNDROME.i(n + 1);
      if ((mask & (1 << (product % 10))) == 0 && (mask & Functions.SYNDROME.i(product)) == 0) {
        return Z.valueOf(n);
      }
    }
    while (true) {
      mLarge = mLarge.add(1);
      final Z next = mLarge.add(1);
      if (((Functions.SYNDROME.i(mLarge) | Functions.SYNDROME.i(next)) & Functions.SYNDROME.i(mLarge.multiply(next))) == 0) {
        return mLarge;
      }
    }
  }
}
