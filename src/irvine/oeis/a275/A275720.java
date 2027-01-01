package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003961;

/**
 * A275720 a(1) = 0; for n &gt; 1, if A003961(n) &gt; A003961(n-1) then a(n) = a(n-1) + 1, otherwise if A003961(n) &lt; A003961(n-1), then a(n) = a(n-1) - 1.
 * @author Gregory Morse
 */
public class A275720 extends Sequence1 {

  private final A003961 mShift = new A003961();
  private Z mPrevious = Z.ONE;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    final Z n = mShift.next();
    mSum = mSum.add(n.compareTo(mPrevious));
    mPrevious = n;
    return mSum;
  }
}
