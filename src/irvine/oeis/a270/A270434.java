package irvine.oeis.a270;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270434 a(n) = A270432(n) - A270433(n).
 * @author Gregory Morse
 */
public class A270434 extends Sequence1 {

  private final BitSet mNegative = new BitSet();
  private int mN = 0;
  private long mSum = 0;

  @Override
  public Z next() {
    // Track whether replacing each prime factor by its successor gives 3 mod 4.
    if (++mN > 1) {
      final int p = Functions.LPF.i(mN);
      mNegative.set(mN, p == mN ? Functions.NEXT_PRIME.l(p) % 4 == 3 : mNegative.get(p) ^ mNegative.get(mN / p));
    }
    // Shifting primes down in 2n-1 gives an even result precisely when 3 divides 2n-1.
    mSum += mNegative.get(mN) == (mN % 3 == 2) ? 1 : -1;
    return Z.valueOf(mSum);
  }
}
