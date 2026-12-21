package irvine.oeis.a370;

import java.util.Map;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A370717 Arithmetic derivative of elements of GF(2)[x], evaluated at x=2.
 * @author Gregory Morse
 */
public class A370717 extends Sequence0 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z sum = Z.ZERO;
    if (!mN.isZero()) {
      for (final Map.Entry<Z, Integer> e : BinaryPolynomial.factor(mN).entrySet()) {
        if ((e.getValue() & 1) != 0) {
          sum = sum.xor(BinaryPolynomial.divideAndRemainder(mN, e.getKey())[0]);
        }
      }
    }
    return sum;
  }
}
