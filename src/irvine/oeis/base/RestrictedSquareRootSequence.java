package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Positive square roots with no trailing zero whose squares use a restricted decimal alphabet.
 * @author Gregory Morse
 */
public class RestrictedSquareRootSequence extends AbstractSequence {
  private final int[] mDigits;
  private final boolean[] mAllowed = new boolean[10];
  private List<Z> mResidues = List.of(Z.ZERO);
  private Z mModulus = Z.ONE;
  private Z mScale = Z.ONE;
  private int mLength = 0;
  private int mWidth = 0;
  private int[] mPrefix;
  private Iterator<Z> mPending = Collections.emptyIterator();

  /**
   * Construct the search.
   * @param offset sequence offset
   * @param digits permitted square digits, in strictly increasing order
   */
  protected RestrictedSquareRootSequence(final int offset, final int... digits) {
    super(offset);
    mDigits = digits.clone();
    int previous = -1;
    for (final int digit : mDigits) {
      if (digit <= previous || digit > 9) {
        throw new IllegalArgumentException("Expected a sorted array of decimal digits");
      }
      mAllowed[digit] = true;
      previous = digit;
    }
    if (previous <= 0) {
      throw new IllegalArgumentException("Need at least one nonzero decimal digit");
    }
  }

  private void liftResidues() {
    final List<Z> next = new ArrayList<>();
    for (int d = 0; d < 10; ++d) {
      final Z add = mModulus.multiply(d);
      for (final Z r : mResidues) {
        final Z k = add.add(r);
        if ((mWidth != 0 || !k.isZero()) && mAllowed[(int) k.square().divide(mModulus).mod(10)]) {
          next.add(k);
        }
      }
    }
    ++mWidth;
    mModulus = mModulus.multiply(10);
    mResidues = next;
  }

  private void newLength() {
    ++mLength;
    final int width = 1 + (mLength - 1) / 3;
    while (mWidth < width) {
      liftResidues();
    }
    mScale = Z.TEN.pow(mLength - width);
    mPrefix = new int[width];
    if (mDigits[0] == 0) {
      mPrefix[0] = 1;
    }
  }

  private Z takePrefix() {
    Z value = Z.ZERO;
    for (final int d : mPrefix) {
      value = value.multiply(10).add(mDigits[d]);
    }
    for (int j = mPrefix.length - 1; j >= 0; --j) {
      if (++mPrefix[j] < mDigits.length) {
        return value;
      }
      mPrefix[j] = 0;
    }
    mPrefix = null;
    return value;
  }

  private boolean allowed(final Z square) {
    final String digits = square.toString();
    for (int j = 0; j < digits.length(); ++j) {
      if (!mAllowed[digits.charAt(j) - '0']) {
        return false;
      }
    }
    return true;
  }

  private Iterator<Z> matching(final Z prefix) {
    final Z squareLower = prefix.multiply(mScale);
    Z low = squareLower.subtract(1).sqrt().add(1);
    final Z high = squareLower.add(mScale).subtract(1).sqrt();
    final List<Z> results = new ArrayList<>();
    // Intersect this high-digit interval with the low-digit residue classes.
    while (low.compareTo(high) <= 0) {
      final Z[] division = low.divideAndRemainder(mModulus);
      final Z base = low.subtract(division[1]);
      final Z limit = high.subtract(base).min(mModulus.subtract(1));
      final int found = Collections.binarySearch(mResidues, division[1]);
      for (int j = found < 0 ? -found - 1 : found; j < mResidues.size() && mResidues.get(j).compareTo(limit) <= 0; ++j) {
        final Z k = base.add(mResidues.get(j));
        if (allowed(k.square())) {
          results.add(k);
        }
      }
      low = base.add(mModulus);
    }
    return results.iterator();
  }

  @Override
  public Z next() {
    while (!mPending.hasNext()) {
      if (mPrefix == null) {
        newLength();
        if (mResidues.isEmpty()) {
          return null;
        }
      }
      mPending = matching(takePrefix());
    }
    return mPending.next();
  }
}
