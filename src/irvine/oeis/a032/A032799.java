package irvine.oeis.a032;

import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A032799 Numbers k such that k equals the sum of its digits raised to the consecutive powers (1,2,3,...).
 * @author Georg Fischer
 */
public class A032799 extends FiniteSequence {

  // Robert Israel's branch and bound: put the widest ranges first.
  private static final class Place {
    private final Z[] mDelta = new Z[10];
    private final int mIndex;
    private final int mFirst;
    private long[] mSums;
    private final long[] mSmall = new long[10];
    private Z mLow = Z.ZERO;
    private Z mHigh = Z.ZERO;

    private Place(final int length, final int position) {
      mFirst = position == 1 && length > 1 ? 1 : 0;
      mIndex = position - 1;
      final Z weight = Z.TEN.pow(length - position);
      for (int d = 0; d < 10; ++d) {
        final Z delta = Z.valueOf(d).pow(position).subtract(weight.multiply(d));
        mDelta[d] = delta;
        mSmall[d] = delta.longValue();
        mLow = mLow.min(delta);
        mHigh = mHigh.max(delta);
      }
    }

    private Z width() {
      return mHigh.subtract(mLow);
    }
  }

  // Precompute the attainable differences on the six narrowest positions.
  private static int fill(final Place[] places, final int k, final long[] sums, final long delta, final int start) {
    int pos = start;
    if (k == places.length) {
      sums[pos] = delta;
      return pos + 1;
    }
    for (final long d : places[k].mSmall) {
      pos = fill(places, k + 1, sums, delta + d, pos);
    }
    return pos;
  }

  private static void search(final TreeSet<Z> terms, final Place[] places, final int k, final Z needed, final char[] digits) {
    if (k == places.length) {
      if (needed.isZero()) {
        terms.add(new Z(new String(digits)));
      }
      return;
    }
    final Place p = places[k];
    if (needed.compareTo(p.mLow) < 0 || needed.compareTo(p.mHigh) > 0) {
      return;
    }
    // Once all suffix bounds fit in 62 bits, even differences fit in a long.
    if (p.mLow.bitLength() <= 62 && p.mHigh.bitLength() <= 62) {
      search(terms, places, k, needed.longValue(), digits);
      return;
    }
    for (int d = p.mFirst; d < 10; ++d) {
      digits[p.mIndex] = (char) ('0' + d);
      search(terms, places, k + 1, needed.subtract(p.mDelta[d]), digits);
    }
  }

  private static void search(final TreeSet<Z> terms, final Place[] places, final int k, final long needed, final char[] digits) {
    final Place p = places[k];
    if (needed < p.mLow.longValue() || needed > p.mHigh.longValue() || (p.mSums != null && Arrays.binarySearch(p.mSums, needed) < 0)) {
      return;
    }
    for (int d = p.mFirst; d < 10; ++d) {
      digits[p.mIndex] = (char) ('0' + d);
      if (k + 1 < places.length) {
        search(terms, places, k + 1, needed - p.mSmall[d], digits);
      } else if (needed == p.mSmall[d]) {
        terms.add(new Z(new String(digits)));
      }
    }
  }

  private static TreeSet<Z> values() {
    final TreeSet<Z> terms = new TreeSet<>();
    // 9 + ... + 9^n < 10^(n-1) for n >= 23.
    for (int n = 1; n <= 22; ++n) {
      final Place[] places = new Place[n];
      for (int k = 0; k < n; ++k) {
        places[k] = new Place(n, k + 1);
      }
      Arrays.sort(places, Comparator.comparing(Place::width).reversed());
      for (int k = n - 2; k >= 0; --k) {
        places[k].mLow = places[k].mLow.add(places[k + 1].mLow);
        places[k].mHigh = places[k].mHigh.add(places[k + 1].mHigh);
      }
      if (n >= 14) {
        final long[] sums = new long[1000000];
        fill(places, n - 6, sums, 0, 0);
        Arrays.sort(sums);
        places[n - 6].mSums = sums;
      }
      search(terms, places, 0, Z.ZERO, new char[n]);
    }
    return terms;
  }

  /** Construct the sequence. */
  public A032799() {
    super(1, FINITE, values());
  }
}
