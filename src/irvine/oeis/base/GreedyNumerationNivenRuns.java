package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Niven runs in Pell and greedy Jacobsthal numeration.
 * @author Gregory Morse
 */
public class GreedyNumerationNivenRuns extends RepresentationNivenRuns {

  private static final int CUTOFF = 1 << 19;
  private static final long LOW_BITS = 0x5555555555555555L;
  private static final long[] PELL = bases(2, 1, 2);
  private static final long[] JACOBSTHAL = bases(3, 2, 1);
  private static final byte[] PELL_SMALL = weights(PELL);
  private static final byte[] JACOBSTHAL_SMALL = weights(JACOBSTHAL);
  private static final long[] PELL_WORDS = pellWords();
  private static final long PELL_PACKED_LIMIT = PELL[31];

  /** Representation to use. */
  protected enum Type {
    /** Greedy Pell expansion. */
    PELL,
    /** Lazy Pell expansion. */
    LAZY_PELL,
    /** Greedy Jacobsthal expansion. */
    JACOBSTHAL
  }

  private final Type mType;

  /**
   * Construct the Niven run sequence.
   * @param type representation family
   * @param length run length
   */
  protected GreedyNumerationNivenRuns(final Type type, final int length) {
    super(length);
    mType = type;
  }

  private static long[] bases(final int second, final int previous, final int current) {
    final List<Long> terms = new ArrayList<>();
    Z a = Z.ONE;
    Z b = Z.valueOf(second);
    while (a.bitLength() <= 62) {
      terms.add(a.longValueExact());
      final Z c = b.multiply(current).add(a.multiply(previous));
      a = b;
      b = c;
    }
    return terms.stream().mapToLong(Long::longValue).toArray();
  }

  private static byte[] weights(final long[] base) {
    final byte[] w = new byte[CUTOFF];
    int k = 0;
    for (int n = 1; n < w.length; ++n) {
      if (n == base[k + 1]) {
        ++k;
      }
      w[n] = (byte) (1 + w[n - (int) base[k]]);
    }
    return w;
  }

  private static long[] pellWords() {
    final long[] w = new long[CUTOFF];
    int k = 0;
    for (int n = 1; n < w.length; ++n) {
      if (n == PELL[k + 1]) {
        ++k;
      }
      w[n] = w[n - (int) PELL[k]] + (1L << (2 * k));
    }
    return w;
  }

  private static int highest(final long[] base, final long n) {
    int lo = 0;
    int hi = base.length;
    while (lo < hi) {
      final int mid = (lo + hi) >>> 1;
      if (base[mid] <= n) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    return lo - 1;
  }

  private int greedyWeight(long n, final long[] base, final byte[] small) {
    int weight = 0;
    if (n >= CUTOFF) {
      for (int k = highest(base, n); n >= CUTOFF; --k) {
        final long d = base[k];
        if (n >= d) {
          final long q = n / d;
          weight += q;
          n -= q * d;
        }
      }
    }
    return weight + small[(int) n];
  }

  private int lazyPellWeight(long n) {
    long word = 0;
    if (n >= CUTOFF) {
      for (int k = highest(PELL, n); n >= CUTOFF; --k) {
        final long d = PELL[k];
        if (n >= d) {
          final long q = n / d;
          word |= q << (2 * k);
          n -= q * d;
        }
      }
    }
    word |= PELL_WORDS[(int) n];
    // Rewrite the leftmost a0b as (a-1)2(b+1) if a>0 and b<2.
    while (true) {
      final long nonzero = (word | (word >>> 1)) & LOW_BITS;
      final long moves = nonzero & ~(nonzero << 2) & ~(((word >>> 1) & LOW_BITS) << 4) & ~15L;
      if (moves == 0) {
        return Long.bitCount(word) + Long.bitCount((word >>> 1) & LOW_BITS);
      }
      word -= 7L << (59 - Long.numberOfLeadingZeros(moves));
    }
  }

  @Override
  protected int weight(final long n) {
    if (mType == Type.LAZY_PELL) {
      return n < PELL_PACKED_LIMIT ? lazyPellWeight(n) : weight(Z.valueOf(n));
    }
    return mType == Type.PELL ? greedyWeight(n, PELL, PELL_SMALL) : greedyWeight(n, JACOBSTHAL, JACOBSTHAL_SMALL);
  }

  @Override
  protected int weight(final Z n) {
    final boolean jacobsthal = mType == Type.JACOBSTHAL;
    final List<Z> base = new ArrayList<>();
    Z a = Z.ONE;
    Z b = Z.valueOf(jacobsthal ? 3 : 2);
    while (a.compareTo(n) <= 0) {
      base.add(a);
      final Z c = jacobsthal ? b.add(a.multiply2()) : b.multiply2().add(a);
      a = b;
      b = c;
    }
    final int[] digits = new int[base.size()];
    Z remaining = n;
    int sum = 0;
    for (int k = digits.length - 1; k >= 0; --k) {
      final Z[] qr = remaining.divideAndRemainder(base.get(k));
      digits[k] = qr[0].intValueExact();
      remaining = qr[1];
      sum += digits[k];
    }
    if (mType == Type.LAZY_PELL) {
      for (int k = digits.length - 1; k >= 2; --k) {
        if (digits[k] > 0 && digits[k - 1] == 0 && digits[k - 2] < 2) {
          --digits[k];
          digits[k - 1] = 2;
          ++digits[k - 2];
          sum += 2;
          k = Math.min(digits.length, k + 3);
        }
      }
    }
    return sum;
  }
}
