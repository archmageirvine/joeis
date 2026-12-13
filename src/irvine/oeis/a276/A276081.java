package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A276081 a(n) = A276075(A260443(n)).
 * @author Gregory Morse
 */
public class A276081 extends Sequence0 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Decode the Stern recurrence directly in its coefficient ring:
    // shifting a prime index multiplies by x; multiplying encodings adds.
    Polynomial<Z> p = RING.zero();
    Polynomial<Z> q = RING.one();
    for (int k = mN.bitLength() - 1; k >= 0; --k) {
      final Polynomial<Z> sum = RING.add(p, q);
      if (mN.testBit(k)) {
        p = sum;
        q = q.shift(1);
      } else {
        p = p.shift(1);
        q = sum;
      }
    }
    Z total = Z.ZERO;
    for (int k = 0; k <= p.degree(); ++k) {
      total = total.add(p.coeff(k).multiply(Functions.FACTORIAL.z(k + 1)));
    }
    return total;
  }
}
