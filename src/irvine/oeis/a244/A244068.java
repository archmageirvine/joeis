package irvine.oeis.a244;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A244068 Consider a number of k digits n = d_(k)*10^(k-1) + d_(k-1)*10^(k-2) + \u2026 + d_(2)*10 + d_(1). Sequence lists the numbers n such that Sum_{i=1..k-1}{sigma(Sum_{j=1..i}{d_(j)*10^(j-1)})} = Sum_{i=1..k-1}{phi(Sum_{j=1..i}{d_(k-j+1)*10^(i-j)})} (see example below).
 * @author Gregory Morse
 */
public class A244068 extends Sequence1 {

  private final LongDynamicLongArray mLeft = new LongDynamicLongArray();
  private final LongDynamicLongArray mRight = new LongDynamicLongArray();
  private final Function1 mPrefix;
  private final Function1 mSuffix;
  private long mN = 9;

  /**
   * Construct the sequence.
   * @param prefix function on proper prefixes
   * @param suffix function on proper suffixes
   */
  protected A244068(final Function1 prefix, final Function1 suffix) {
    mPrefix = prefix;
    mSuffix = suffix;
  }

  /** Construct the sequence. */
  public A244068() {
    this(Functions.SIGMA1, Functions.PHI);
  }

  static long value(final LongDynamicLongArray cache, final Function1 f, final long n) {
    final long v = cache.get(n);
    if (v != 0 || n == 0) {
      return v;
    }
    final long result = f.l(n);
    cache.set(n, result);
    return result;
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      long sum = 0;
      for (long d = 10; d <= mN; d *= 10) {
        sum += value(mLeft, mPrefix, mN / d) - value(mRight, mSuffix, mN % d);
      }
      if (sum == 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
