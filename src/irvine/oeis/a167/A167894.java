package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003319;

/**
 * A167894 Expansion of g.f.: 1/(Sum_{k &gt;= 0} k!*x^k).
 * @author Georg Fischer
 */
public class A167894 extends Sequence0 {

  private final A003319 mSource = new A003319();

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mN == 0 ? mSource.next() : mSource.next().negate();
  }
}
