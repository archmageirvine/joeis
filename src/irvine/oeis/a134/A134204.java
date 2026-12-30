package irvine.oeis.a134;

import java.util.HashSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A134204 a(0)=2; for n &gt; 0, a(n) = smallest prime not occurring earlier in the sequence such that a(n-1) + a(n) is a multiple of n. If no such prime exists, the sequence terminates.
 * @author Gregory Morse
 */
public class A134204 extends Sequence0 {

  private final HashSet<Long> mUsed = new HashSet<>();
  private long mLast;
  private long mN = -1;

  protected A134204(final long start) {
    mLast = start;
    mUsed.add(2L);
  }

  /** Construct the sequence. */
  public A134204() {
    this(2);
  }

  protected long modulus(final long n) {
    return n;
  }

  @Override
  public Z next() {
    if (mLast == 0) {
      return null;
    }
    if (++mN > 0) {
      final long m = modulus(mN);
      if (m % mLast == 0) {
        // The only possible prime would be the previous term itself.
        mLast = 0;
        return null;
      }
      long q = m - mLast % m;
      while (!Predicates.PRIME.is(q) || mUsed.contains(q)) {
        q = Math.addExact(q, m);
      }
      mLast = q;
    }
    mUsed.add(mLast);
    return Z.valueOf(mLast);
  }
}
