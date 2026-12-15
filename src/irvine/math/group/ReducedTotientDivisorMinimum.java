package irvine.math.group;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Minimum moduli for a given divisor count of a reduced totient.
 * @author Gregory Morse
 */
public final class ReducedTotientDivisorMinimum {

  private static final class Profile {
    private final int[] mExponents;
    private final Z mLeast;

    private Profile(final int[] exponents, final Z least) {
      mExponents = exponents;
      mLeast = least;
    }
  }

  private final Fast mPrime = new Fast();
  private Z mBest;

  private ReducedTotientDivisorMinimum() {
  }

  private static int[] divisors(final int n) {
    return Arrays.stream(Jaguar.factor(n).divisors()).mapToInt(Z::intValueExact).toArray();
  }

  private void profiles(final List<Profile> profiles, final int[] exponents, final int j,
                        final int n, final Z lastPrime, final Z least) {
    if (n == 1) {
      profiles.add(new Profile(Arrays.copyOf(exponents, j), least));
    } else {
      final Z p = mPrime.nextPrime(lastPrime);
      for (final int d : divisors(n)) {
        if (d > 1) {
          exponents[j] = d - 1;
          profiles(profiles, exponents, j + 1, n / d, p, least.multiply(p.pow(d - 1)));
        }
      }
    }
  }

  private void check(final Z exponent) {
    final Z modulus = ReducedTotientInverse.smallest(exponent);
    if (!modulus.isZero()) {
      mBest = mBest.min(modulus);
    }
  }

  private void enumerate(final int[] exponents, final int j, final Z lastPrime, final Z product) {
    if (j == exponents.length) {
      check(product);
      return;
    }
    for (Z p = mPrime.nextPrime(lastPrime); ; p = mPrime.nextPrime(p)) {
      final Z part = product.multiply(p.pow(exponents[j]));
      Z lower = part;
      Z next = p;
      for (int k = j + 1; k < exponents.length && lower.compareTo(mBest) < 0; ++k) {
        next = mPrime.nextPrime(next);
        lower = lower.multiply(next.pow(exponents[k]));
      }
      // The exact reduced totient of a smaller modulus must itself be smaller.
      if (lower.compareTo(mBest) >= 0) {
        break;
      }
      enumerate(exponents, j + 1, p, part);
    }
  }

  private Z solve(final int n, final boolean half) {
    if (n == 1) {
      return half ? Z.THREE : Z.ONE;
    }
    final int shift = half ? 1 : 0;
    mBest = Z.ONE.shiftLeft(n + 1 + shift);
    final List<Profile> profiles = new ArrayList<>();
    final int[] exponents = new int[Integer.SIZE - Integer.numberOfLeadingZeros(n) + 1];
    // Choose d(2^e) if counting the full exponent and d(2^(e-1))
    // if counting half of it. The remaining factors of n choose the
    // exponents at the odd primes in increasing prime order.
    for (final int d : divisors(n)) {
      if (d > 1 || half) {
        exponents[0] = d - 1 + shift;
        profiles(profiles, exponents, 1, n / d, Z.TWO, Z.ONE.shiftLeft(exponents[0]));
      }
    }
    profiles.sort(Comparator.comparing(a -> a.mLeast));
    // The target formed with the smallest available primes in a
    // profile is often attainable and gives an early incumbent.
    for (final Profile profile : profiles) {
      if (profile.mLeast.compareTo(mBest) >= 0) {
        break;
      }
      check(profile.mLeast);
    }
    for (final Profile profile : profiles) {
      if (profile.mLeast.compareTo(mBest) >= 0) {
        break;
      }
      enumerate(profile.mExponents, 1, Z.TWO, Z.ONE.shiftLeft(profile.mExponents[0]));
    }
    return mBest;
  }

  /**
   * Find the first modulus with the given divisor count.
   * @param n positive number of divisors
   * @param half count divisors of half the reduced totient for modulus at least 3
   * @return the minimum modulus
   */
  public static Z smallest(final int n, final boolean half) {
    return new ReducedTotientDivisorMinimum().solve(n, half);
  }
}
