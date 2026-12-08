package irvine.oeis.a005;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.PrimeCountSieve;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Rank, common-prefix and ancestor operations in the Doudna tree.
 * @author Gregory Morse
 */
public final class DoudnaTree {

  private DoudnaTree() { }

  private static int primeIndex(final Z prime) {
    final long p = prime.longValueExact();
    // Keep Puma's dense prime-count cache bounded; quotient sieving uses
    // only square-root space for occasional large factors.
    return Math.toIntExact(p <= (1 << 22) ? Functions.PRIME_PI.l(p) : PrimeCountSieve.count(p));
  }

  // From least significant to most significant, prime p_i contributes
  // its exponent-many one bits at position pi(p_i)-1 plus the number
  // of earlier one bits. The gaps are runs of consecutive zero bits.
  private static final class Label {
    private final Z[] mPrimes;
    private final int[] mIndices;
    private final int[] mExponents;
    private final int mLength;

    private Label(final Z n) {
      this(Jaguar.factor(n));
    }

    private Label(final FactorSequence fs) {
      mPrimes = fs.toZArray();
      mIndices = new int[mPrimes.length];
      mExponents = new int[mPrimes.length];
      for (int i = 0; i < mPrimes.length; ++i) {
        mIndices[i] = primeIndex(mPrimes[i]);
        mExponents[i] = fs.getExponent(mPrimes[i]);
      }
      mLength = mPrimes.length == 0 ? 0
        : Math.toIntExact(fs.bigOmega() + (long) mIndices[mPrimes.length - 1] - 1);
    }

    private int gap(final int i) {
      return mIndices[i] - (i == 0 ? 1 : mIndices[i - 1]);
    }

    private int commonLength(final Label other) {
      int length = 0;
      int i = mPrimes.length;
      int j = other.mPrimes.length;
      while (i > 0 && j > 0) {
        final int a = mExponents[--i];
        final int b = other.mExponents[--j];
        length += Math.min(a, b);
        if (a != b) {
          break;
        }
        final int u = gap(i);
        final int v = other.gap(j);
        length += Math.min(u, v);
        if (u != v) {
          break;
        }
      }
      return length;
    }

    private Z prefixLabel(final int length) {
      final int skip = mLength - length;
      int discarded = 0;
      int ones = 0;
      Z result = Z.ONE;
      for (int i = 0; i < mPrimes.length; ++i) {
        final int position = mIndices[i] - 1 + ones;
        final int removed = Math.max(0, Math.min(mExponents[i], skip - position));
        discarded += removed;
        final int keep = mExponents[i] - removed;
        if (keep > 0) {
          final int shift = skip - discarded;
          final Z p = shift == 0 ? mPrimes[i] : Functions.PRIME.z(mIndices[i] - shift);
          result = result.multiply(p.pow(keep));
        }
        ones += mExponents[i];
      }
      return result;
    }

    private Z rank() {
      Z result = Z.ZERO;
      int ones = 0;
      for (int i = 0; i < mPrimes.length; ++i) {
        final int exponent = mExponents[i];
        final Z bits = Z.ONE.shiftLeft(exponent).subtract(1);
        result = result.or(bits.shiftLeft(mIndices[i] - 1 + ones));
        ones += exponent;
      }
      return result;
    }

    private Z prefixRank(int width) {
      Z result = Z.ZERO;
      for (int i = mPrimes.length - 1; i >= 0 && width > 0; --i) {
        final int ones = Math.min(width, mExponents[i]);
        result = result.add(1).shiftLeft(ones).subtract(1);
        width -= ones;
        final int zeros = Math.min(width, gap(i));
        result = result.shiftLeft(zeros);
        width -= zeros;
      }
      return result;
    }
  }

  /**
   * Return the zero-based binary rank of a positive label.
   * @param n label
   * @return rank
   */
  public static Z rank(final Z n) {
    return new Label(n).rank();
  }

  /**
   * Compute the binary width of the rank of a positive label.
   * @param n label
   * @return depth from the root
   */
  public static int depth(final Z n) {
    if (n.isOne()) {
      return 0;
    }
    final FactorSequence fs = Jaguar.factor(n);
    return Math.toIntExact((long) fs.bigOmega() + primeIndex(fs.largestPrimeFactor()) - 1);
  }

  /**
   * Return the length of the common prefix of the two label ranks.
   * @param n first label
   * @param k second label
   * @return common prefix length
   */
  public static int commonLength(final Z n, final Z k) {
    if (n.isOne() || k.isOne()) {
      return 0;
    }
    return n.equals(k) ? depth(n) : new Label(n).commonLength(new Label(k));
  }

  /**
   * Return the upward distance from the first label to the common ancestor.
   * @param n first label
   * @param k second label
   * @return distance
   */
  public static int distance(final Z n, final Z k) {
    if (n.isOne() || n.equals(k)) {
      return 0;
    }
    final Label label = new Label(n);
    return label.mLength - label.commonLength(new Label(k));
  }

  /**
   * Return the upward distance from a label to its common ancestor with
   * its divisor sum, reusing the factorization of the first label.
   * @param n label
   * @return distance
   */
  public static int divisorSumDistance(final Z n) {
    if (n.isOne()) {
      return 0;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Label label = new Label(fs);
    return label.mLength - label.commonLength(new Label(fs.sigma()));
  }

  /**
   * Upper bound for the depth of any composite label up to a bound.
   * @param n upper bound, at least 4
   * @return maximum possible depth bound
   */
  public static int compositeDepthBound(final long n) {
    // The largest prime factor is at most n / 2, and the total
    // number of prime factors with multiplicity is at most log_2(n).
    return primeIndex(Z.valueOf(n / 2)) + Long.SIZE - Long.numberOfLeadingZeros(n) - 2;
  }

  /**
   * Return the nearest common ancestor of two positive labels.
   * @param n first label
   * @param k second label
   * @return ancestor
   */
  public static Z ancestor(final Z n, final Z k) {
    if (n.isOne() || k.isOne()) {
      return Z.ONE;
    }
    if (n.equals(k)) {
      return n;
    }
    final Label label = new Label(n);
    return label.prefixLabel(label.commonLength(new Label(k)));
  }

  /**
   * Return the common-prefix length of a binary rank and the rank of a label.
   * @param rank zero-based rank
   * @param n label
   * @return common prefix length
   */
  public static int prefixLength(final Z rank, final Z n) {
    if (rank.isZero() || n.isOne()) {
      return 0;
    }
    final Label label = new Label(n);
    final int width = Math.min(rank.bitLength(), label.mLength);
    return width - rank.shiftRight(rank.bitLength() - width).xor(label.prefixRank(width)).bitLength();
  }

  /**
   * Interchange left and right steps below the first fork.
   * @param rank zero-based rank
   * @return the rank in the mirrored tree
   */
  public static Z mirror(final Z rank) {
    return rank.isZero() ? rank : rank.xor(Z.ONE.shiftLeft(rank.bitLength() - 1).subtract(1));
  }
}
