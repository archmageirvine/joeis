package irvine.oeis.a348;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A348086 Variation of the EKG sequence A064413: a(n) is the smallest number not already used which shares a factor with a(n-1) and has a different number of divisors than a(n-1).
 * @author Gregory Morse
 */
public class A348086 extends Sequence1 {

  private final Set<Long> mUsed = new HashSet<>();
  private long mLast = 0;

  @Override
  public Z next() {
    long k = 1;
    if (mLast > 1) {
      final long tau = Functions.SIGMA0.l(mLast);
      while (mUsed.contains(k) || Functions.GCD.l(k, mLast) == 1 || Functions.SIGMA0.l(k) == tau) {
        ++k;
      }
    } else {
      k = mLast + 1;
    }
    mUsed.add(k);
    mLast = k;
    return Z.valueOf(k);
  }
}
