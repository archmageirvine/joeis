package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000984;
import irvine.oeis.a003.A003418;

/**
 * A119636 a(n) = lcm(1,...,2n+4)/((n+1)*binomial(2n+2, n+1)).
 * @author Gregory Morse
 */
public class A119636 extends Sequence0 {

  private final Sequence mLcm = new A003418().skip(3);
  private final Sequence mCentral = new A000984().skip(1);
  private long mN = 0;

  @Override
  public Z next() {
    mLcm.next();
    return mLcm.next().divide(mCentral.next().multiply(++mN));
  }
}
