package irvine.oeis.a025;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a014.A014431;

/**
 * A025235 a(n) = (1/2)*A014431(n+2).
 * @author Sean A. Irvine
 */
public class A025235 extends Sequence0 {

  private final A014431 mSeq = new A014431();
  private int mN = 1;

  @Override
  public Z next() {
    return mSeq.a(++mN).divide2();
  }
}
