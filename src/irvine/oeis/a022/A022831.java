package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;

/**
 * A022831 a(n) = c(1)p(1) + ... + c(n)p(n), where c(i) = 1 if a(i-1) &lt;= p(i) and c(i) = -1 if a(i-1) &gt; p(i), for i = 1,...,n (p(i) = primes).
 * @author Sean A. Irvine
 */
public class A022831 extends AbstractSequence {

  private final Sequence mPrimes;
  private final boolean mAddOnEquality;
  private Z mSum = Z.ZERO;

  A022831(final int offset, final Sequence primes, final boolean addOnEquality) {
    super(offset);
    mPrimes = primes;
    mAddOnEquality = addOnEquality;
  }

  /** Construct the sequence. */
  public A022831() {
    this(1, new A000040(), true);
  }

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    mSum = mSum.signedAdd(mSum.compareTo(p) < (mAddOnEquality ? 1 : 0), p);
    return mSum;
  }
}
