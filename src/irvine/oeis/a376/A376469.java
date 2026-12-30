package irvine.oeis.a376;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376469 Starts of runs of 3 consecutive integers in which each member of the run has at least one divisor of the form p^e with p &lt;= e, where p is a prime.
 * @author Gregory Morse
 */
public class A376469 extends Sequence1 {

  private final List<Long> mPowers = new ArrayList<>();
  private long mN = 0;

  /** Construct the sequence. */
  public A376469() {
    final Fast prime = new Fast();
    for (long p = 2; ; p = prime.nextPrime(p)) {
      final Z power = Z.valueOf(p).pow(p);
      if (power.bitLength() > 63) {
        break;
      }
      mPowers.add(power.longValueExact());
    }
  }

  private boolean matches(final long n) {
    for (final long d : mPowers) {
      if (d > n) {
        break;
      }
      if (n % d == 0) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    // At most two positions can be covered by multiples of 4 and 27.
    while (true) {
      long skip = Long.MAX_VALUE;
      for (int k = 2; k < mPowers.size(); ++k) {
        final long d = mPowers.get(k);
        skip = Math.min(skip, d - mN % d);
      }
      mN = Math.addExact(mN, Math.max(1, skip - 2));
      if (matches(mN) && matches(mN + 1) && matches(mN + 2)) {
        return Z.valueOf(mN);
      }
    }
  }
}
