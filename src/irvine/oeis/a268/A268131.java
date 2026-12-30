package irvine.oeis.a268;

import java.util.HashSet;
import java.util.Set;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A268131 If a(n) is not squarefree, then a(n+1) = a(n) + a(n-1), else a(n+1) is the smallest positive integer not occurring earlier.
 * @author Gregory Morse
 */
public class A268131 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mOlder = Z.ONE;
  private Z mLast = Z.ZERO;

  protected boolean useSum(final Z n) {
    return !Predicates.SQUARE_FREE.is(n);
  }

  @Override
  public Z next() {
    final Z t = mUsed.size() >= 2 && useSum(mLast) ? mLast.add(mOlder) : mLeast;
    mUsed.add(t);
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mOlder = mLast;
    mLast = t;
    return t;
  }
}
