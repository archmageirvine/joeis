package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Adjacent ranks surviving a fixed number of Zeckendorf-weight divisions.
 * @author Gregory Morse
 */
public class AdjacentZeckendorfQuotients extends Sequence1 {

  private static final int LOW_INDEX = 26;
  private static final long[] FIB = fibonacci();
  private static final int WIDTH = (int) FIB[LOW_INDEX];
  private static final byte[] WEIGHTS = weights();
  private final int mDepth;
  private final Map<Long, List<Residues>> mGroups = new HashMap<>();
  private Z mStart = Z.ZERO;
  private Iterator<Z> mPending = Collections.emptyIterator();

  /**
   * Choose the number of integral divisions required for both n and n+1.
   * @param depth number of divisions
   */
  protected AdjacentZeckendorfQuotients(final int depth) {
    mDepth = depth;
  }

  private static long[] fibonacci() {
    final long[] f = new long[91];
    f[0] = 1;
    f[1] = 2;
    for (int j = 2; j < f.length; ++j) {
      f[j] = f[j - 1] + f[j - 2];
    }
    return f;
  }

  private static byte[] weights() {
    final byte[] w = new byte[WIDTH];
    for (int j = 0; j < LOW_INDEX; ++j) {
      final int lo = (int) FIB[j];
      final int hi = (int) FIB[j + 1];
      for (int k = lo; k < hi; ++k) {
        w[k] = (byte) (1 + w[k - lo]);
      }
    }
    return w;
  }

  private static int floorIndex(final long n) {
    final int i = Arrays.binarySearch(FIB, n);
    return i < 0 ? -i - 2 : i;
  }

  private static int weight(long n) {
    int total = 0;
    while (n >= WIDTH) {
      n -= FIB[floorIndex(n)];
      ++total;
    }
    return total + WEIGHTS[(int) n];
  }

  private static boolean survives(long n, final int depth) {
    for (int j = 0; j < depth; ++j) {
      final int w = weight(n);
      if (w == 1) {
        return true;
      }
      if (n % w != 0) {
        return false;
      }
      n /= w;
    }
    return true;
  }

  private static boolean survives(Z n, final int depth) {
    if (n.bitLength() <= 63) {
      return survives(n.longValueExact(), depth);
    }
    for (int j = 0; j < depth; ++j) {
      final int w = ZeckendorfQuotient.weightOf(n).intValueExact();
      if (w == 1) {
        return true;
      }
      if (n.mod(w) != 0) {
        return false;
      }
      n = n.divide(w);
    }
    return true;
  }

  private static int gcd(int a, int b) {
    while (b != 0) {
      final int t = a % b;
      a = b;
      b = t;
    }
    return a;
  }

  private static long pair(final int a, final int b) {
    return ((long) a << 32) + b;
  }

  private static final class Residues {
    private final int mA;
    private final int mB;
    private final int mResidue;
    private final int[] mCounts;
    private final int[][] mRanks;

    private Residues(final int a, final int b) {
      mA = a;
      mB = b;
      int r = 0;
      while ((r + 1) % b != 0) {
        r += a;
      }
      mResidue = r;
      mCounts = new int[a * b];
      mRanks = new int[a * b][];
    }
  }

  private static List<Residues> residues(final int high, final int size) {
    final Map<Long, Residues> groups = new HashMap<>();
    for (int r = 0; r < size - 1; ++r) {
      final int a = high + WEIGHTS[r];
      final int b = high + WEIGHTS[r + 1];
      if (a > 0) {
        final Residues g = groups.computeIfAbsent(pair(a, b), key -> gcd(a, b) == 1 ? new Residues(a, b) : null);
        if (g != null) {
          ++g.mCounts[r % g.mRanks.length];
        }
      }
    }
    for (final Residues g : groups.values()) {
      for (int j = 0; j < g.mRanks.length; ++j) {
        g.mRanks[j] = new int[g.mCounts[j]];
        g.mCounts[j] = 0;
      }
    }
    for (int r = 0; r < size - 1; ++r) {
      final Residues g = groups.get(pair(high + WEIGHTS[r], high + WEIGHTS[r + 1]));
      if (g != null) {
        final int i = r % g.mRanks.length;
        g.mRanks[i][g.mCounts[i]++] = r;
      }
    }
    return new ArrayList<>(groups.values());
  }

  private Iterator<Z> advance() {
    final boolean primitive = mStart.bitLength() < 63;
    final long start = primitive ? mStart.longValueExact() : 0;
    // At a block boundary the suffix starts at zero. If the last prefix
    // digit is set, the next lower digit is forced to be zero.
    int prefixWeight = 0;
    boolean boundaryDigit = false;
    if (primitive) {
      long remaining = start;
      while (remaining != 0) {
        final int index = floorIndex(remaining);
        remaining -= FIB[index];
        ++prefixWeight;
        boundaryDigit |= index == LOW_INDEX;
      }
    } else {
      final Z cutoff = Z.valueOf(WIDTH);
      Z high = cutoff;
      Z low = Z.valueOf(FIB[LOW_INDEX - 1]);
      while (high.compareTo(mStart) <= 0) {
        final Z next = high.add(low);
        low = high;
        high = next;
      }
      Z remaining = mStart;
      while (high.compareTo(cutoff) >= 0) {
        if (remaining.compareTo(high) >= 0) {
          remaining = remaining.subtract(high);
          ++prefixWeight;
          boundaryDigit |= high.equals(cutoff);
        }
        final Z previous = high.subtract(low);
        high = low;
        low = previous;
      }
    }
    final int high = prefixWeight;
    final int size = boundaryDigit ? (int) FIB[LOW_INDEX - 1] : WIDTH;
    final List<Z> accepted = new ArrayList<>();
    final List<Residues> groups = mGroups.computeIfAbsent(pair(high, size), key -> residues(high, size));
    for (final Residues g : groups) {
      final int modulus = g.mRanks.length;
      final int i = Math.floorMod(g.mResidue - (int) mStart.mod(modulus), modulus);
      // Interior candidates are a pair of divisible values precisely at
      // the selected residue. Check the remaining quotient conditions.
      for (final int r : g.mRanks[i]) {
        if (primitive) {
          final long n = start + r;
          if (survives(n / g.mA, mDepth - 1) && survives((n + 1) / g.mB, mDepth - 1)) {
            accepted.add(Z.valueOf(n));
          }
        } else {
          final Z n = mStart.add(r);
          if (survives(n.divide(g.mA), mDepth - 1) && survives(n.add(1).divide(g.mB), mDepth - 1)) {
            accepted.add(n);
          }
        }
      }
    }
    final Z end = mStart.add(size - 1);
    if (survives(end, mDepth) && survives(end.add(1), mDepth)) {
      accepted.add(end);
    }
    mStart = end.add(1);
    Collections.sort(accepted);
    return accepted.iterator();
  }

  @Override
  public Z next() {
    while (!mPending.hasNext()) {
      mPending = advance();
    }
    return mPending.next();
  }
}
