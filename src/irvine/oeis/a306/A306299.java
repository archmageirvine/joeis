package irvine.oeis.a306;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A306299 Number of binary carry-connected subsets of [n] containing n (for n &gt; 0).
 * @author Gregory Morse
 */
public class A306299 extends Sequence0 {

  // mMarked[b] counts families using all b bits, weighted by (x-1)^#components.
  private final List<Z[]> mMarked = new ArrayList<>();
  private final List<Z> mConnected = new ArrayList<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A306299() {
    mMarked.add(new Z[] {Z.ONE});
    mConnected.add(Z.ZERO);
  }

  private void extend(final int b) {
    // Separate the component containing the first bit (which must be present).
    Z connected = Z.ONE.shiftLeft((1L << b) - 1).subtract(Z.ONE.shiftLeft((1L << (b - 1)) - 1));
    for (int j = 1; j < b; ++j) {
      connected = connected.subtract(Binomial.binomial(b - 1, j - 1).multiply(mConnected.get(j)).shiftLeft((1L << (b - j)) - 1));
    }
    mConnected.add(connected);
    final Z[] counts = new Z[b + 1];
    Arrays.fill(counts, Z.ZERO);
    for (int j = 1; j <= b; ++j) {
      final Z ways = Binomial.binomial(b - 1, j - 1).multiply(mConnected.get(j));
      final Z[] rest = mMarked.get(b - j);
      for (int k = 0; k < rest.length; ++k) {
        final Z term = ways.multiply(rest[k]);
        counts[k] = counts[k].subtract(term);
        counts[k + 1] = counts[k + 1].add(term);
      }
    }
    mMarked.add(counts);
  }

  // Mark any subset of the components disjoint from n. Each such component
  // is either unmarked or weighted by x-1, giving net weight x.
  Z[] additions(final int n) {
    final int free = (Integer.highestOneBit(n) - 1) & ~n;
    final Z[] counts = new Z[Integer.bitCount(free) + 1];
    Arrays.fill(counts, Z.ZERO);
    for (int mask = free; ; mask = (mask - 1) & free) {
      final int b = Integer.bitCount(mask);
      while (mMarked.size() <= b) {
        extend(mMarked.size());
      }
      int choices = 0;
      for (int i = 1; i < n; ++i) {
        if ((i & mask) == 0) {
          ++choices;
        }
      }
      final Z[] marked = mMarked.get(b);
      for (int k = 0; k < marked.length; ++k) {
        counts[k] = counts[k].add(marked[k].shiftLeft(choices));
      }
      if (mask == 0) {
        return counts;
      }
    }
  }

  @Override
  public Z next() {
    return mN++ == 0 ? Z.ONE : additions(mN - 1)[0];
  }
}
