package irvine.oeis.a078;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.predicate.Predicates;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A078660 Expansion of Product_{ n &gt;= 2, n not of the form 2^k-1 } (1+x^n).
 * @author Sean A. Irvine
 */
public class A078660 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  protected int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Polynomial<Z> prod = RING.one();
    for (int k = 2; k <= mN; ++k) {
      if (!Predicates.POWER_OF_TWO.is(k + 1)) {
        prod = RING.multiply(prod, RING.onePlusXToTheN(k), mN);
      }
    }
    return prod.coeff(mN);
  }
}
