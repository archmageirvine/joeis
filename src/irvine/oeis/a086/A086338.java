package irvine.oeis.a086;

import irvine.math.group.GaloisField;
import irvine.math.polynomial.IrreduciblePolynomials;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A086338 Numbers n such that the trinomial x^n + x + 1 is irreducible over GF(11).
 * @author Sean A. Irvine
 */
public class A086338 extends Sequence1 {

  private static final GaloisField GF11 = new GaloisField(11);
  private int mN = -1;

  @Override
  public Z next() {
    while (true) {
      if (++mN <= 1) {
        return Z.valueOf(mN);
      }
      if (IrreduciblePolynomials.isIrreducibleTrinomial(GF11, mN, 1)) {
        return Z.valueOf(mN);
      }
    }
  }
}

