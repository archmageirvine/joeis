package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a005.A005797;

/**
 * A002639 Numerators of expansion of Jacobi nome q in parameter m.
 * @author Sean A. Irvine
 */
public class A002639 extends Sequence0 {

  private final A005797 mNome = new A005797();
  private long mN = -1;

  @Override
  public Z next() {
    return new Q(mNome.next(), Z.ONE.shiftLeft(4 * ++mN)).num();
  }
}
