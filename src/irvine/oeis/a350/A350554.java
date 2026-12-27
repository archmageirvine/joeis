package irvine.oeis.a350;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350554 a(1) = 0; for n&gt;0, a(n) is the smallest k in A350552 which is not yet a term and is such that k + a(n-1) is in A350552.
 * @author Gregory Morse
 */
public class A350554 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mPrevious = null;
  private Z mLeast = Z.ONE;

  private static boolean sameWeight(final Z n) {
    return n.bitCount() == Functions.ARD.z(n).bitCount();
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      mPrevious = Z.ZERO;
      return mPrevious;
    }
    Z k = mLeast;
    while (mUsed.contains(k) || !sameWeight(k) || !sameWeight(k.add(mPrevious))) {
      k = k.add(1);
    }
    mUsed.add(k);
    while (mUsed.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mPrevious = k;
    return k;
  }
}
