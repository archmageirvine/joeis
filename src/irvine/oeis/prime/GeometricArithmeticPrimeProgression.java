package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Prime progressions with either a variable difference or a variable first prime.
 * @author Gregory Morse
 */
public class GeometricArithmeticPrimeProgression extends Sequence1 {
  private static final int SIEVE_END = 1009;
  private static final int MAX_RESIDUES = 200000;
  private final Z[] mPowers;
  private final boolean mFixedSpacing;
  private final int mFirstTerm;
  private final List<boolean[]> mExtra = new ArrayList<>();
  private long[] mResidues = {0};
  private long mModulus = 1;
  private Z mCycle = Z.ZERO;
  private int mPosition = -1;
  private int mSmall = 0;

  /**
   * Choose the progression.
   * @param base first term and geometric ratio
   * @param length number of terms
   */
  protected GeometricArithmeticPrimeProgression(final int base, final int length) {
    this(base, base, length);
  }

  /**
   * Choose the progression b*r^j + j*d, with a prime first term b.
   * @param base first term
   * @param ratio geometric ratio (1 for an arithmetic progression)
   * @param length number of terms
   */
  protected GeometricArithmeticPrimeProgression(final int base, final int ratio, final int length) {
    this(powers(base, ratio, length), false);
  }

  /**
   * Choose the progression a + j*d with fixed difference d.
   * @param length number of terms
   * @param spacing common difference
   */
  protected GeometricArithmeticPrimeProgression(final int length, final long spacing) {
    this(offsets(length, spacing), true);
  }

  private static Z[] powers(final int base, final int ratio, final int length) {
    final Z[] p = new Z[length];
    p[0] = Z.valueOf(base);
    for (int j = 1; j < length; ++j) {
      p[j] = p[j - 1].multiply(ratio);
    }
    return p;
  }

  private static Z[] offsets(final int length, final long spacing) {
    final Z[] p = new Z[length];
    for (int j = 0; j < length; ++j) {
      p[j] = Z.valueOf(spacing).multiply(j);
    }
    return p;
  }

  private GeometricArithmeticPrimeProgression(final Z[] terms, final boolean fixedSpacing) {
    mPowers = terms;
    mFixedSpacing = fixedSpacing;
    mFirstTerm = fixedSpacing ? 0 : 1;
    final int length = terms.length;
    final Fast prime = new Fast();
    for (int p = 2; p <= SIEVE_END; p = (int) prime.nextPrime(p)) {
      final boolean[] allowed = new boolean[p];
      final int[] powers = new int[length];
      for (int j = mFirstTerm; j < length; ++j) {
        powers[j] = (int) mPowers[j].mod(p);
      }
      int count = 0;
      for (int r = 0; r < p; ++r) {
        int j = mFirstTerm;
        while (j < length && (powers[j] + (mFixedSpacing ? r : j * r)) % p != 0) {
          ++j;
        }
        if (j == length) {
          allowed[r] = true;
          ++count;
        }
      }
      if ((long) count * mResidues.length <= MAX_RESIDUES && mModulus <= Long.MAX_VALUE / 4 / p) {
        final long[] residues = new long[count * mResidues.length];
        int pos = 0;
        for (int k = 0; k < p; ++k) {
          final long shift = k * mModulus;
          for (final long r : mResidues) {
            final long d = r + shift;
            if (allowed[(int) (d % p)]) {
              residues[pos++] = d;
            }
          }
        }
        mModulus *= p;
        mResidues = residues;
      } else {
        mExtra.add(allowed);
      }
    }
  }

  private boolean matches(final Z d) {
    for (int j = mFirstTerm; j < mPowers.length; ++j) {
      if (!mPowers[j].add(mFixedSpacing ? d : d.multiply(j)).isPrime()) {
        return false;
      }
    }
    return true;
  }

  private boolean survives(final long d) {
    for (final boolean[] allowed : mExtra) {
      if (!allowed[(int) (d % allowed.length)]) {
        return false;
      }
    }
    return true;
  }

  private boolean survives(final Z d) {
    for (final boolean[] allowed : mExtra) {
      if (!allowed[(int) d.mod(allowed.length)]) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // At small differences a progression member can equal a sieve prime.
    while (mSmall < SIEVE_END) {
      final Z d = Z.valueOf(++mSmall);
      if (matches(d)) {
        return d;
      }
    }
    while (true) {
      if (++mPosition == mResidues.length) {
        mPosition = 0;
        mCycle = mCycle.add(mModulus);
      }
      final long r = mResidues[mPosition];
      if (mCycle.bitLength() < Long.SIZE - 1) {
        final long d = mCycle.longValueExact() + r;
        if (d > SIEVE_END && survives(d)) {
          final Z value = Z.valueOf(d);
          if (matches(value)) {
            return value;
          }
        }
      } else {
        final Z d = mCycle.add(r);
        if (survives(d) && matches(d)) {
          return d;
        }
      }
    }
  }
}
