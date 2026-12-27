package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003418;

/**
 * A218492 a(n) = lcm(1,...,L(n)), where L(n) = n-th Lucas number.
 * @author Gregory Morse
 */
public class A218492 extends Sequence0 {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return mLcm.a(Functions.LUCAS.z(n));
  }
}
