package irvine.oeis.a092;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A092123 Largest coefficient in expansion of P(0)=x, P(n+1)=P(n)*[1+P(n)].
 * @author Gregory Morse
 */
public class A092123 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mP = RING.x();

  @Override
  public Z next() {
    final Z res = java.util.Collections.max(mP);
    mP = RING.add(mP, RING.multiply(mP, mP));
    return res;
  }
}
