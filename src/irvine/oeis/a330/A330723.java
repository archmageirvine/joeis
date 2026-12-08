package irvine.oeis.a330;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A330723 Numbers k such that A033468(k) = A033468(k+1).
 * @author Gregory Morse
 */
public class A330723 extends Sequence1 {
  private final Map<Long, Map<Long, Residue>> mSums = new HashMap<>();
  private long mS = 0;

  private static long squarePlusOne(final long x) {
    return Math.addExact(Math.multiplyExact(x, x), 1);
  }

  private static final class Residue {
    private final long mPrime;
    private final long mStep;
    private final long mScale;
    private final long mModulus;
    private long mLeft;
    private long mRight;
    private long mValue = 0;

    private Residue(final long prime, final long step, final long scale, final long left) {
      mPrime = prime;
      mStep = step;
      mScale = scale;
      mModulus = scale / step * prime;
      mLeft = left;
      mRight = step - left;
    }

    private long scaledInverse(final long unit, final long scale) {
      return LongUtils.modMultiply(scale, LongUtils.modInverse(unit, mModulus), mModulus);
    }

    private long advance(final long next, final long end) {
      long j = next;
      while (j < end) {
        long unit = squarePlusOne(j);
        long scale = mScale;
        do {
          unit /= mPrime;
          scale /= mPrime;
        } while (unit % mPrime == 0);
        mValue = LongUtils.modAdd(mValue, scaledInverse(unit, scale), mModulus);
        j += mStep;
      }
      return j;
    }

    private boolean unchanged(final long s, final long d) {
      mLeft = advance(mLeft, s);
      mRight = advance(mRight, s);
      // p^E*S is known modulo p^(E-e+1); terms of smaller denominator
      // valuation vanish. The p-part of the denominator is unchanged
      // iff both scaled residues are nonzero: if a residue has smaller
      // valuation than E-e, adding this term already preserves it.
      final long term = scaledInverse(d / mStep, mScale / mStep);
      return mValue != 0 && LongUtils.modAdd(mValue, term, mModulus) != 0;
    }
  }

  private boolean unchanged(final long s, final long d) {
    final FactorSequence fs = Jaguar.factor(d);
    final Z[] primes = fs.toZArray();
    final long[] powers = new long[primes.length];
    for (int k = 0; k < primes.length; ++k) {
      powers[k] = primes[k].pow(fs.getExponent(primes[k])).longValueExact();
      // If p^e > 2*s, neither root of x^2 = -1 mod p^e occurs before s.
      if (powers[k] > 2 * s) {
        return false;
      }
    }
    for (int k = primes.length - 1; k >= 0; --k) {
      final long p = primes[k].longValueExact();
      final long step = powers[k];
      final long r = s % step;
      long root = Math.min(r, step - r);
      long scale = step;
      final long bound = squarePlusOne(s - 1);
      // Hensel lift the smaller root while a root still occurs before s.
      // Thus scale is the largest p-power needed to clear previous denominators.
      while (scale <= bound / p) {
        final long correction = LongUtils.modMultiply(Math.floorMod(-squarePlusOne(root) / scale, p),
          LongUtils.modInverse(2 * root, p), p);
        final long next = scale * p;
        final long lifted = root + scale * correction;
        root = Math.min(lifted, next - lifted);
        if (root >= s) {
          break;
        }
        scale = next;
      }
      final long base = scale;
      final Residue sum = mSums.computeIfAbsent(step, key -> new HashMap<>())
        .computeIfAbsent(base, key -> new Residue(p, step, base, Math.min(r, step - r)));
      if (!sum.unchanged(s, d)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      // For odd s the added term has 2-adic valuation -1; no previous
      // term has smaller valuation, so the 2-part of the denominator toggles.
      mS += 2;
    } while (!unchanged(mS, squarePlusOne(mS)));
    return Z.valueOf(mS - 1);
  }
}
