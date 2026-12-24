package irvine.oeis.a400;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A400776 Number of 2-colorings of the vertices of the n X n triangular lattice on a torus with no monochromatic triangle.
 * @author Sean A. Irvine
 */
public class A400776 extends Sequence2 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private int mN = 1;

  private Z p(final int n, final int s, final int t) {
    return RING.resultant(RING.subtract(RING.monomial(Z.ONE, n), RING.monomial(Z.valueOf(s), 0)), RING.subtract(RING.pow(RING.onePlusXToTheN(1), n), RING.monomial(Z.NEG_ONE.pow(n).multiply(t), 0)));
  }

  @Override
  public Z next() {
    ++mN;
    return Z.NEG_ONE.pow(mN).multiply(p(mN, 1, 1)).add(p(mN, -1, 1).multiply(3)).divide2().abs();
  }
}
