package irvine.oeis.a216;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A216842 Degree of the smallest irreducible polynomial factor for the polynomial (x^(2n+1)+1)/(x+1) over GF(2).
 * @author Gregory Morse
 */
public class A216842 extends Sequence0 {
  private Z mOdd = Z.NEG_ONE;

  @Override
  public Z next() {
    mOdd = mOdd.add(2);
    if (mOdd.isOne()) {
      return Z.ZERO;
    }
    // For an order e, the factor degree is ord_e(2). If p divides e,
    // then ord_p(2) divides ord_e(2), so it suffices to test primes.
    Z min = mOdd;
    for (final Z p : Jaguar.factor(mOdd).toZArray()) {
      min = min.min(Functions.ORDER.z(p, Z.TWO));
    }
    return min;
  }
}
