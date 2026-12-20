package irvine.oeis.a005;

import irvine.math.group.PolynomialRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a004.A004013;

/**
 * A005876 Theta series of cubic lattice with respect to edge.
 * @author Sean A. Irvine
 */
public class A005876 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return RING.multiply(A004013.phi(mN), RING.pow(A004013.psi(mN), 2, mN)).coeff(mN).multiply2();
  }
}
