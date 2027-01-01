package irvine.oeis.a115;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115884 Numbers k such that the k-th prime plus k gives a palindrome.
 * @author Gregory Morse
 */
public class A115884 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mN = 0;
  private final boolean mReturnSum;

  protected A115884(final boolean returnSum) {
    mReturnSum = returnSum;
  }

  /** Construct the sequence. */
  public A115884() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      final long sum = Math.addExact(mPrimes.nextPrime(), ++mN);
      if (Predicates.PALINDROME.is(sum)) {
        return Z.valueOf(mReturnSum ? sum : mN);
      }
    }
  }
}
