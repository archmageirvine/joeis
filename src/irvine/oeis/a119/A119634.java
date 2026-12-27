package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003418;

/**
 * A119634 a(n) = lcm(1,...,2n+2)/2.
 * @author Gregory Morse
 */
public class A119634 extends Sequence0 {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return mLcm.a(2L * n + 2).divide2();
  }
}
