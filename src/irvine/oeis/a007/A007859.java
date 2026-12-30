package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007859 Number of matchings in rooted plane trees on n nodes.
 * @author Gregory Morse
 */
public class A007859 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> P = Polynomial.create(1, 1, 1);
  private static final Polynomial<Z> D = Polynomial.create(2, 4, 3);
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    // With W = x P(W)^2, all matchings have g.f. x (1 + W) P(W).
    // Apply Lagrange inversion, then discard the empty matching on each tree.
    return RING.multiply(D, RING.pow(P, 2L * mN, mN - 1), mN - 1).coeff(mN - 1).divide(mN).subtract(Functions.CATALAN.z(mN));
  }
}
