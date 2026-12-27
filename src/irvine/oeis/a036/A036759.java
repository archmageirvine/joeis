package irvine.oeis.a036;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A036759 Number of mirror-symmetrical edge-rooted tree-like octagonal systems.
 * @author Sean A. Irvine
 */
public class A036759 extends Sequence1 {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> C1 = Polynomial.create(0, -2, 1);
  private static final Polynomial<Z> C2 = Polynomial.create(2, -6, 2);
  private static final Polynomial<Z> C3 = Polynomial.create(0, 2, 1);
  private static final Polynomial<Z> C4 = Polynomial.create(-2, 3, 1);
  protected Polynomial<Z> mV = RING.zero();
  protected int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Polynomial<Z> v2 = RING.multiply(mV, mV, mN);
    final Polynomial<Z> v3 = RING.multiply(mV, v2, mN);
    // Solve C4 * v = C1 * v^3 + C2 * v^2 - C3 one coefficient at a time.
    final Z t = RING.multiply(v3, C1, mN).coeff(mN).add(RING.multiply(v2, C2, mN).coeff(mN));
    final Z v = t.subtract(C3.coeff(mN)).subtract(RING.multiply(mV, C4, mN).coeff(mN)).divide(C4.coeff(0));
    mV = RING.add(mV, RING.monomial(v, mN));
    return mV.coeff(mN);
  }
}
