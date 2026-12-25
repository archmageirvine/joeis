package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Numbers reached by a Keith recurrence initialized by the digits of a rational multiple.
 * @author Gregory Morse
 */
public class ScaledKeithSequence extends Sequence1 {

  private final int mBase;
  private final int mNumerator;
  private final int mDenominator;
  private Iterator<Z> mSolutions = Collections.emptyIterator();
  private int mLength = 1;

  /**
   * Construct the sequence, starting with seeds of at least two digits.
   * @param base digit base
   * @param numerator numerator of the scaling ratio
   * @param denominator denominator of the scaling ratio
   */
  protected ScaledKeithSequence(final int base, final int numerator, final int denominator) {
    mBase = base;
    mNumerator = numerator;
    mDenominator = denominator;
  }

  // Keep the search data for one digit length together.
  private final class DigitSearch {
    private final Set<Z> mResults;
    private final Integer[] mOrder;
    private final Z[] mPlace;
    private final Z[] mCoeff;
    private final Z[] mLo;
    private final Z[] mHi;
    private final Z[] mGcd;
    private final int mSplit;
    private final Map<Z, List<Z>> mTails = new HashMap<>();

    private DigitSearch(final Set<Z> results, final Integer[] order, final Z[] place, final Z[] coeff,
                        final Z[] lo, final Z[] hi, final Z[] gcd) {
      mResults = results;
      mOrder = order;
      mPlace = place;
      mCoeff = coeff;
      mLo = lo;
      mHi = hi;
      mGcd = gcd;
      mSplit = order.length - Math.min(4, order.length / 2);
    }

    private void tails(final int level, final Z sum, final Z seed) {
      if (level == mOrder.length) {
        mTails.computeIfAbsent(sum, k -> new ArrayList<>()).add(seed);
        return;
      }
      final int i = mOrder[level];
      for (int digit = i == 0 ? 1 : 0; digit < mBase; ++digit) {
        tails(level + 1, sum.add(mCoeff[i].multiply(digit)), seed.add(mPlace[i].multiply(digit)));
      }
    }

    private void search(final int level, final Z residual, final Z seed) {
      if (residual.compareTo(mLo[level]) < 0 || residual.compareTo(mHi[level]) > 0
        || (mGcd[level].compareTo(Z.ONE) > 0 && !residual.mod(mGcd[level]).isZero())) {
        return;
      }
      if (level == mSplit) {
        final List<Z> matches = mTails.get(residual);
        if (matches != null) {
          for (final Z tail : matches) {
            final Z[] qr = seed.add(tail).multiply(mDenominator).divideAndRemainder(Z.valueOf(mNumerator));
            if (qr[1].isZero()) {
              mResults.add(qr[0]);
            }
          }
        }
        return;
      }
      final int i = mOrder[level];
      for (int digit = i == 0 ? 1 : 0; digit < mBase; ++digit) {
        search(level + 1, residual.subtract(mCoeff[i].multiply(digit)), seed.add(mPlace[i].multiply(digit)));
      }
    }

    private void run() {
      mTails.clear();
      tails(mSplit, Z.ZERO, Z.ZERO);
      search(0, Z.ZERO, Z.ZERO);
    }
  }

  private Iterator<Z> solutions(final int length) {
    final Set<Z> solutions = new TreeSet<>();
    final Integer[] order = new Integer[length];
    final Z[] place = new Z[length];
    for (int i = 0; i < length; ++i) {
      place[i] = Z.valueOf(mBase).pow(length - 1 - i);
      order[i] = i;
    }
    final Z[][] history = new Z[length][length];
    for (int i = 0; i < length; ++i) {
      Arrays.fill(history[i], Z.ZERO);
      history[i][i] = Z.ONE;
    }
    final Z[] weight = new Z[length];
    Arrays.fill(weight, Z.ONE);
    final Z[] coeff = new Z[length];
    final Z[] lo = new Z[length + 1];
    final Z[] hi = new Z[length + 1];
    final Z[] gcd = new Z[length + 1];
    lo[length] = Z.ZERO;
    hi[length] = Z.ZERO;
    gcd[length] = Z.ZERO;
    final DigitSearch search = new DigitSearch(solutions, order, place, coeff, lo, hi, gcd);
    int step = 0;
    while (true) {
      boolean positive = true;
      for (int i = 0; i < length; ++i) {
        coeff[i] = weight[i].multiply(mNumerator).subtract(place[i].multiply(mDenominator));
        positive &= coeff[i].signum() > 0;
      }
      // Each weight is nondecreasing. All longer sums now exceed every target.
      if (positive) {
        return solutions.iterator();
      }
      Arrays.sort(order, Comparator.comparing((Integer i) -> coeff[i].abs()).reversed());
      for (int k = length - 1; k >= 0; --k) {
        final int i = order[k];
        final Z a = i == 0 ? coeff[i] : Z.ZERO;
        final Z b = coeff[i].multiply(mBase - 1);
        lo[k] = lo[k + 1].add(a.min(b));
        hi[k] = hi[k + 1].add(a.max(b));
        gcd[k] = gcd[k + 1].gcd(coeff[i].abs());
      }
      if (lo[0].signum() <= 0 && hi[0].signum() >= 0) {
        search.run();
      }
      for (int i = 0; i < length; ++i) {
        final Z dropped = history[step][i];
        history[step][i] = weight[i];
        weight[i] = weight[i].multiply2().subtract(dropped);
      }
      step = (step + 1) % length;
    }
  }

  @Override
  public Z next() {
    while (!mSolutions.hasNext()) {
      mSolutions = solutions(++mLength);
    }
    return mSolutions.next();
  }
}
