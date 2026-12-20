package irvine.oeis.a059;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.StringUtils;

/**
 * A059391 a(1)=4; a(n) is the smallest number m &gt; a(n-1) such that Omega(m + a(i)) = Omega(m) - Omega(a(i)) for i = 1..(n-1) where Omega(k) is the number of prime divisors of k counted with multiplicity.
 * @author Sean A. Irvine
 */
public class A059391 extends Sequence1 {

  private static final int BLOCK = 1 << 16;
  private final boolean mVerbose = "true".equals(System.getProperty("oeis.verbose"));
  private final List<Long> mTerms = new ArrayList<>();
  private final List<Integer> mOmegas = new ArrayList<>();
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(BLOCK, (p, e) -> 1L << e);
  private final long mStart;
  private long mLow = 0;

  protected A059391(final long start) {
    mStart = start;
  }

  /** Construct the sequence. */
  public A059391() {
    this(4);
  }

  protected long argument(final long m, final long t) {
    return Math.addExact(m, t);
  }

  protected int required(final int omega, final int previous) {
    return omega - previous;
  }

  private int omega(final long n) {
    // The sieve computes 2^Omega, a multiplicative function.
    return n >= mLow && n - mLow < BLOCK
      ? Long.numberOfTrailingZeros(mSieve.value((int) (n - mLow)))
      : Functions.BIG_OMEGA.i(n);
  }

  private boolean isOk(final long m, final int count) {
    for (int k = 0; k < mTerms.size(); ++k) {
      final int want = required(count, mOmegas.get(k));
      if (want < 0 || omega(argument(m, mTerms.get(k))) != want) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    long m = mTerms.isEmpty() ? mStart : Math.incrementExact(mTerms.get(mTerms.size() - 1));
    while (true) {
      if (mLow == 0 || m - mLow >= BLOCK) {
        mLow = m;
        mSieve.sieve(mLow, 1);
      }
      final int count = omega(m);
      if (isOk(m, count)) {
        mTerms.add(m);
        mOmegas.add(count);
        return Z.valueOf(m);
      }
      if (mVerbose && m % 100000000 == 0) {
        StringUtils.message("Search complete to " + m);
      }
      m = Math.incrementExact(m);
    }
  }
}
