package irvine.oeis.a034;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A034701 a(n) is the smallest number not of the form a(i) (1&lt;=i&lt;=n-1) or a(i)+a(n-1) (1&lt;=i&lt;=n-2).
 * @author Sean A. Irvine
 */
public class A034701 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    while (mUsed.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    Z n = mLeast;
    while (mUsed.contains(n) || (!n.equals(mPrev.multiply2()) && mUsed.contains(n.subtract(mPrev)))) {
      n = n.add(1);
    }
    mUsed.add(n);
    mPrev = n;
    return n;
  }
}
