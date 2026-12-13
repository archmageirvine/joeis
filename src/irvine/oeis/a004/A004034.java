package irvine.oeis.a004;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.OddUnimodularThetaSeries;
import irvine.oeis.Sequence0;

/**
 * A004034 Theta series of Leech lattice with respect to deep hole of type A_1.
 * @author Gregory Morse
 */
public class A004034 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  // Weight enumerator of the extended binary Golay code.
  private static final int[][] GOLAY = {{8, 759}, {12, 2576}, {16, 759}, {24, 1}};
  private Polynomial<Z> mEven;
  private Polynomial<Z> mOdd;
  private int mPrecision = 0;
  private int mNorm = 1;

  private void expand(final int precision) {
    // Shift by (4,0,...,0)/sqrt(8), interchanging the sum conditions modulo 8.
    final Polynomial<Z> t3 = ThetaFunctions.theta3z(precision / 2).substitutePower(2);
    final Polynomial<Z> t4 = ThetaFunctions.theta4z(precision / 2).substitutePower(2);
    final Polynomial<Z> t2 = ThetaFunctions.theta2z4(precision / 2).substitutePower(2);
    Polynomial<Z> twiceEven = RING.subtract(RING.pow(t3, 24, precision), RING.pow(t4, 24, precision));
    for (final int[] word : GOLAY) {
      final Polynomial<Z> term = RING.multiply(RING.pow(t3, 24 - word[0], precision), RING.pow(t2, word[0] / 4, precision), precision);
      twiceEven = RING.add(twiceEven, RING.multiply(term, Z.valueOf(word[1])));
    }
    mEven = twiceEven;
    // In the odd-coordinate coset, the parity projection retains even degrees of psi^24.
    mOdd = RING.pow(OddUnimodularThetaSeries.psi(precision), 24, precision);
    mPrecision = precision;
  }

  @Override
  public Z next() {
    if (++mNorm > mPrecision) {
      expand(2 * mNorm);
    }
    return (mNorm & 1) == 0 ? mEven.coeff(mNorm).divide2() : mOdd.coeff(mNorm - 3).shiftLeft(12);
  }
}
