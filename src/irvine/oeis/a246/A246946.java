package irvine.oeis.a246;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A246946 a(1)=6; for n &gt; 1, a(n) is the least integer not occurring earlier such that a(n) shares exactly two distinct prime divisors with a(n-1).
 * @author Gregory Morse
 */
public class A246946 extends Sequence1 {

  private final Set<Long> mUsed = new HashSet<>();
  private final int mCount;
  private long mLast;

  protected A246946(final int count, final long start) {
    mCount = count;
    mLast = start;
  }

  /** Construct the sequence. */
  public A246946() {
    this(2, 6);
  }

  @Override
  public Z next() {
    if (!mUsed.isEmpty()) {
      long best = Long.MAX_VALUE;
      // The gcd must be one of these divisors. Search its multiples.
      for (final Z d : Jaguar.factor(mLast).divisors()) {
        final long step = d.longValueExact();
        if (Functions.OMEGA.i(step) == mCount) {
          for (long k = step; k < best; k = Math.addExact(k, step)) {
            if (!mUsed.contains(k) && Functions.GCD.l(k, mLast) == step) {
              best = k;
              break;
            }
          }
        }
      }
      if (best == Long.MAX_VALUE) {
        throw new ArithmeticException();
      }
      mLast = best;
    }
    mUsed.add(mLast);
    return Z.valueOf(mLast);
  }
}
