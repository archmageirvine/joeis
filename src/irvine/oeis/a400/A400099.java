package irvine.oeis.a400;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400099 Numbers k such that the trajectory of k-&gt;ord(6,k) reaches 1 before reaching a number not coprime to 6. Here ord(b,k) is the multiplicative order of b modulo k.
 * @author Gregory Morse
 */
public class A400099 extends Sequence1 {

  private final int mBase;
  private final boolean[] mResidue;
  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mGood = new TreeSet<>();
  private final Map<Long, Z> mPowers = new HashMap<>();
  private long mLimit = 1;
  private long mN = 0;

  protected A400099(final int base) {
    mBase = base;
    mGood.add(1L);
    // An element of odd order is a square. Quadratic reciprocity
    // makes this test periodic modulo four times the base.
    mResidue = new boolean[4 * base];
    for (int k = 1; k < mResidue.length; k += 2) {
      mResidue[k] = Functions.JACOBI.i(base, k) == 1;
    }
  }

  /** Construct the sequence. */
  public A400099() {
    this(6);
  }

  // Every good prime p has a good odd order d dividing (p-1)/2.
  // Conversely, any prime p = 2kd + 1 dividing base^d - 1 is good.
  private void primes(final TreeSet<Long> next, final long d, final long hi) {
    final long step = 2 * d;
    Z power = d <= 256 ? mPowers.computeIfAbsent(d, k -> Z.valueOf(mBase).pow(k).subtract(1)) : null;
    for (long p = ((mLimit - 1) / step + 1) * step + 1; p <= hi; p += step) {
      if (power != null && power.compareTo(p) < 0) {
        break;
      }
      if (!mResidue[(int) (p % mResidue.length)] || (p > 13 && (p % 3 == 0 || p % 5 == 0 || p % 7 == 0 || p % 11 == 0 || p % 13 == 0))) {
        continue;
      }
      if ((power == null ? LongUtils.modPow(mBase, d, p) == 1 : power.mod(p) == 0) && mPrime.isPrime(p)) {
        next.add(p);
        if (power != null) {
          do {
            power = power.divide(p);
          } while (power.mod(p) == 0);
          mPowers.put(d, power);
        }
      }
    }
  }

  private void extend() {
    // At most double the bound so all proper factors and orders are known.
    final long hi = Math.addExact(mLimit, Math.min(mLimit, 4000000L));
    final TreeSet<Long> next = new TreeSet<>();
    for (final long d : mGood) {
      if (d > (hi - 1) / 2) {
        break;
      }
      primes(next, d, hi);
      if (d > 1 && d <= hi / d) {
        for (final long k : mGood.subSet(Math.max(d, mLimit / d + 1), true, hi / d, true)) {
          next.add(k * d);
        }
      }
    }
    mGood.addAll(next);
    mLimit = hi;
  }

  @Override
  public Z next() {
    while (mN == mGood.last()) {
      extend();
    }
    mN = mGood.higher(mN);
    return Z.valueOf(mN);
  }
}
