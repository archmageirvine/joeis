package irvine.oeis.a005;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002024;

/**
 * A005230 Stern's sequence: a(1) = 1, a(n+1) is the sum of the m preceding terms, where m*(m-1)/2 &lt; n &lt;= m*(m+1)/2 or equivalently m = ceiling((sqrt(8*n+1)-1)/2) = A002024(n).
 * @author Sean A. Irvine
 */
public class A005230 extends Sequence1 {

  private final A002024 mLim = new A002024();
  private final ArrayDeque<Z> mWindow = new ArrayDeque<>();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    if (!mWindow.isEmpty() && mWindow.size() > mLim.next().intValueExact()) {
      mSum = mSum.subtract(mWindow.removeFirst());
    }
    final Z term = mWindow.isEmpty() ? Z.ONE : mSum;
    mWindow.addLast(term);
    mSum = mSum.add(term);
    return term;
  }
}
