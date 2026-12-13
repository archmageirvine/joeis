package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a270.A270562;

/**
 * A258781 a(n) is the greatest positive integer k such that lambda(k) &lt;= n where lambda is the Carmichael lambda function (A002322).
 * @author Gregory Morse
 */
public class A258781 extends Sequence1 {
  private final A270562 mLargest = new A270562();
  private Z mMax = Z.ZERO;

  @Override
  public Z next() {
    mMax = mMax.max(mLargest.next());
    return mMax;
  }
}
