package irvine.oeis.a328;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328047 Permutation of positive integers: a(1) = 1. For n &gt; 1, a(n) is the smallest positive integer not already in the sequence such that bigomega(a(n)) != bigomega(a(n-1)), where bigomega(i) is A001222(i).
 * @author Gregory Morse
 */
public class A328047 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private int mPrevious = -1;

  @Override
  public Z next() {
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    for (Z k = mLeast; ; k = k.add(1)) {
      if (!mUsed.contains(k)) {
        final int count = Functions.BIG_OMEGA.i(k);
        if (count != mPrevious) {
          mUsed.add(k);
          mPrevious = count;
          return k;
        }
      }
    }
  }
}
