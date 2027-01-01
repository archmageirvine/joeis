package irvine.oeis.a115;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115897 Numbers k such that sigma(k) + phi(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115897 extends Sequence1 {

  private static final int BLOCK = 1 << 15;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK);
  private final boolean mIncludeIndex;
  private long mN = 0;

  protected A115897(final boolean includeIndex) {
    mIncludeIndex = includeIndex;
  }

  /** Construct the sequence. */
  public A115897() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN % BLOCK);
      ++mN;
      if (k == 0) {
        mPhi.sieve(mN, 1);
        mSigma.sieve(mN, 1);
      }
      final long sum = Math.addExact(mPhi.value(k), mSigma.value(k));
      if (Predicates.PALINDROME.is(mIncludeIndex ? Math.addExact(sum, mN) : sum)) {
        return Z.valueOf(mN);
      }
    }
  }
}
