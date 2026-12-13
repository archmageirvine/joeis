package irvine.oeis.a058;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A058952 Coefficients of monic primitive irreducible polynomials over GF(4) listed in lexicographic order.
 * @author Gregory Morse
 */
public class A058952 extends Sequence1 {
  private Z mCode = Z.THREE;
  private Z mDegreeStart = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      mCode = mCode.add(1);
      if (mCode.compareTo(mDegreeStart.multiply2()) >= 0) {
        mDegreeStart = mDegreeStart.shiftLeft(2);
        mCode = mDegreeStart;
      }
      if (mCode.mod(4) != 0) {
        Z a = Z.ZERO;
        Z b = Z.ZERO;
        for (int k = mCode.bitLength() / 2; k >= 0; --k) {
          a = a.multiply2().add(mCode.testBit(2 * k) ? 1 : 0);
          b = b.multiply2().add(mCode.testBit(2 * k + 1) ? 1 : 0);
        }
        // The norm of a+w*b is a^2+a*b+b^2, where w^2+w+1=0.
        // A root of order 4^d-1 has degree 2*d over GF(2).
        final Z norm = BinaryPolynomial.multiply(a, a).xor(BinaryPolynomial.multiply(a, b)).xor(BinaryPolynomial.multiply(b, b));
        if (BinaryPolynomial.isPrimitive(norm)) {
          return new Z(mCode.toString(4));
        }
      }
    }
  }
}
