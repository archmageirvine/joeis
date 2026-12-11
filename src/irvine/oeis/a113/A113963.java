package irvine.oeis.a113;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A113963 a(1)=1; for n&gt;1, a(n) is the smallest positive integer not occurring earlier in the sequence where |a(n)-a(n-1)| does not divide (a(n)+a(n-1)).
 * @author Gregory Morse
 */
public class A113963 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    Z k = mLeast;
    if (!mPrev.isZero()) {
      final Z twicePrevious = mPrev.multiply2();
      while (mUsed.contains(k) || twicePrevious.mod(k.subtract(mPrev).abs()).isZero()) {
        k = k.add(1);
      }
    }
    mUsed.add(k);
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mPrev = k;
    return k;
  }
}
