package irvine.oeis.a338;

import java.util.HashSet;
import java.util.Set;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A338938 a(1)=0. For n &gt;= 2, let S be the sum of all nonprime digits in a(1), a(2), ... a(n-1) and let P be the next prime not already in the sequence. If S is a nonprime number less than P and not already in the sequence, a(n) = S. Otherwise, a(n) = P.
 * @author Gregory Morse
 */
public class A338938 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private final Sequence mSource;
  private final boolean mPrime;
  private Z mSum = Z.ZERO;
  private Z mNext;

  protected A338938(final Sequence source, final boolean prime) {
    mSource = source;
    mPrime = prime;
  }

  /** Construct the sequence. */
  public A338938() {
    this(new A000040(), false);
  }

  @Override
  public Z next() {
    if (mNext == null) {
      mNext = mSource.next();
    }
    final Z res;
    if (mSeen.isEmpty()) {
      res = mPrime ? Z.ONE : Z.ZERO;
    } else if (mSum.compareTo(mNext) < 0 && !mSeen.contains(mSum) && mSum.isProbablePrime() == mPrime) {
      res = mSum;
    } else {
      res = mNext;
      mNext = null;
    }
    mSeen.add(res);
    for (final char c : res.toString().toCharArray()) {
      final int d = c - '0';
      if (Predicates.PRIME.is(d) == mPrime) {
        mSum = mSum.add(d);
      }
    }
    return res;
  }
}
