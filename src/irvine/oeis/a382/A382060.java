package irvine.oeis.a382;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A382060 Number of rooted ordered trees with n nodes such that the degree of each node is less than or equal to its depth plus one.
 * @author Gregory Morse
 */
public class A382060 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Polynomial<Z> trees = RING.one();
    for (int depth = mN - 2; depth >= 0; --depth) {
      final int limit = mN - depth - 1;
      final Polynomial<Z> child = trees.shift(1);
      Polynomial<Z> row = RING.one();
      for (int k = 1; k <= Math.min(limit, depth + 1); ++k) {
        row = RING.add(RING.one(), RING.multiply(child, row, limit));
      }
      trees = row;
    }
    return trees.coeff(mN - 1);
  }
}
