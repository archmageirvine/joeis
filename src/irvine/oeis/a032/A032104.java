package irvine.oeis.a032;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A032104 Shifts left 2 places under "BHK" (reversible, identity, unlabeled) transform.
 * @author Sean A. Irvine
 */
public class A032104 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = RING.empty();
  private int mN = 0;
  {
    mA.add(Z.ZERO);
  }

  @Override
  public Z next() {
    if (++mN < 3) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    final Z t = A032101.bhk(mA).coeff(mN - 2);
    mA.add(t);
    return t;
  }
}
