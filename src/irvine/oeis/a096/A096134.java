package irvine.oeis.a096;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A096134 a(1) = 2; for n &gt; 1: a(n) = least multiple m of n such that m is coprime to n+1 and the absolute difference of a(n) and a(n-1) is a prime distinct from all earlier such differences of consecutive terms.
 * @author Gregory Morse
 */
public class A096134 extends Sequence1 {

  private final HashSet<Long> mSeen = new HashSet<>();
  private long mLast;
  private long mN = 0;

  protected A096134(final long start) {
    mLast = start;
  }

  /** Construct the sequence. */
  public A096134() {
    this(2);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      for (long k = mN; ; k = Math.addExact(k, mN)) {
        final long d = Math.abs(k - mLast);
        if (Functions.GCD.l(k, mN + 1) == 1 && Predicates.PRIME.is(d) && mSeen.add(d)) {
          mLast = k;
          break;
        }
      }
    }
    return Z.valueOf(mLast);
  }
}
