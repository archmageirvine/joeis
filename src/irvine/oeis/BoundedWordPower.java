package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Diagonal coefficients of a power of the bounded-word generating function.
 * @author Gregory Morse
 */
final class BoundedWordPower {
  private static final class Term {
    private final int mCoefficient;
    private final int mMask;
    private final int mDrop;

    private Term(final int coefficient, final int mask, final int drop) {
      mCoefficient = coefficient;
      mMask = mask;
      mDrop = drop;
    }
  }

  private static final class Quotient {
    private final Term[][] mTerms;
    private Z[] mPrev;
    private Z[] mHere;
    private Z mLow;
    private Z mDiff;

    private Quotient(final int digits, final int m, final int slice, final int step, final boolean denominator) {
      final List<Term> polynomial = new ArrayList<>();
      for (int mask = 1; mask < 1 << digits; ++mask) {
        int c = BoundedWordRookTransfer.minor(mask, mask, step, denominator);
        if (denominator && (Integer.bitCount(mask) & 1) != 0) {
          c = -c;
        }
        if (c != 0) {
          int drop = 0;
          for (int j = 0, power = 1; j + 1 < digits; ++j, power *= m + 1) {
            if ((mask & (1 << j)) != 0) {
              drop += power;
            }
          }
          polynomial.add(new Term(c, mask, drop));
        }
      }
      mTerms = new Term[1 << digits][];
      for (int allowed = 0; allowed < mTerms.length; ++allowed) {
        final List<Term> subset = new ArrayList<>();
        for (final Term t : polynomial) {
          if ((t.mMask & allowed) == t.mMask) {
            subset.add(t);
          }
        }
        mTerms[allowed] = subset.toArray(new Term[0]);
      }
      mPrev = new Z[slice];
      mHere = new Z[slice];
    }

    private void evaluate(final int position, final int support, final int outer, final int pivot) {
      Z with = Z.ZERO;
      Z without = Z.ZERO;
      // Characteristic determinants are multiaffine, so a derivative
      // in the selected coordinate merely selects terms containing it.
      for (final Term t : mTerms[support]) {
        final Z value = ((t.mMask & outer) != 0 ? mPrev : mHere)[position - t.mDrop];
        if ((t.mMask & pivot) == 0) {
          without = t.mCoefficient == 1 ? without.add(value) : t.mCoefficient == -1 ? without.subtract(value)
            : without.add(value.multiply(t.mCoefficient));
        } else {
          with = t.mCoefficient == 1 ? with.add(value) : t.mCoefficient == -1 ? with.subtract(value)
            : with.add(value.multiply(t.mCoefficient));
        }
      }
      mDiff = with;
      mLow = with.add(without);
    }

    private void advance() {
      final Z[] old = mPrev;
      mPrev = mHere;
      mHere = old;
    }
  }

  private BoundedWordPower() {
  }

  static Z count(final int letters, final int m, final int step, final int q) {
    int slice = 1;
    for (int j = 1; j < letters; ++j) {
      slice *= m + 1;
    }
    final Quotient num = new Quotient(letters, m, slice, step, false);
    final Quotient den = new Quotient(letters, m, slice, step, true);
    final int[] digits = new int[letters];
    final int outer = 1 << (letters - 1);
    Z value = Z.ONE;
    for (int t = 0; t <= m; ++t) {
      digits[letters - 1] = t;
      int support = t == 0 ? 0 : outer;
      for (int j = 0; j < slice; ++j) {
        if (support == 0) {
          num.mHere[j] = Z.ONE;
          den.mHere[j] = Z.ONE;
        } else {
          final int pivot = support & -support;
          num.evaluate(j, support, outer, pivot);
          den.evaluate(j, support, outer, pivot);
          final int degree = digits[Integer.numberOfTrailingZeros(pivot)];
          // For F=(N/D)^q, its logarithmic derivative is q(N'/N-D'/D).
          // All terms contributing to this coefficient use smaller indices
          // of F/N and F/D. Store those two quotients for subsequent steps.
          value = num.mDiff.subtract(den.mDiff).multiply(q).divide(degree);
          num.mHere[j] = value.subtract(num.mLow);
          den.mHere[j] = value.subtract(den.mLow);
        }
        for (int k = 0; k + 1 < letters; ++k) {
          if (digits[k] < m) {
            ++digits[k];
            support |= 1 << k;
            break;
          }
          digits[k] = 0;
          support &= ~(1 << k);
        }
      }
      num.advance();
      den.advance();
    }
    return value;
  }
}
