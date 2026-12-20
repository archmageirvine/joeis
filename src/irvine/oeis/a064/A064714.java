package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Sequence0;

/**
 * A064714 Define q(0)=1, q(1)=1, q(2)=1, q(n)=q(abs(n-q(n-2)))+q(abs(n-q(n-3))) (A063892); then a(0) = 1, a(n)=a(n-1)+2*(q(n)-n/2), n &gt; 0.
 * @author Sean A. Irvine
 */
public class A064714 extends Sequence0 {

  private final CachedSequence mQ = new CachedSequence(0, Integer.class, (self, n) -> n <= 2 ? Z.ONE
    : self.a(Math.abs(n - self.a(n - 2).intValueExact())).add(self.a(Math.abs(n - self.a(n - 3).intValueExact()))));
  private int mN = -1;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (++mN > 0) {
      mA = mA.add(mQ.a(mN).multiply2().subtract(mN));
    }
    return mA;
  }
}
