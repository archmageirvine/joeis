package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Continued fraction of a positive irrational computable real.
 * @author Gregory Morse
 */
public class CertifiedContinuedFractionSequence extends AbstractSequence {

  private final CR mX;
  private Z mA = Z.ONE;
  private Z mB = Z.ZERO;
  private Z mC = Z.ZERO;
  private Z mD = Z.ONE;
  private int mBits = 16;

  /**
   * Construct the continued fraction.
   * @param offset sequence offset
   * @param x underlying positive irrational number
   */
  public CertifiedContinuedFractionSequence(final int offset, final CR x) {
    super(offset);
    mX = x;
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = mX.getApprox(-mBits);
      final Z left = value.subtract(1);
      final Z right = value.add(1);
      // Apply the accumulated fractional-linear transformation to
      // both dyadic endpoints without building a nested CR expression.
      final Z b = mB.shiftLeft(mBits);
      final Z d = mD.shiftLeft(mBits);
      final Z leftD = mC.multiply(left).add(d);
      final Z rightD = mC.multiply(right).add(d);
      if (leftD.signum() > 0 && rightD.signum() > 0) {
        final Z leftN = mA.multiply(left).add(b);
        final Z rightN = mA.multiply(right).add(b);
        if (leftN.signum() >= 0 && rightN.signum() >= 0) {
          final Z q = leftN.divide(leftD);
          if (q.equals(rightN.divide(rightD))) {
            final Z c = mA.subtract(q.multiply(mC));
            final Z e = mB.subtract(q.multiply(mD));
            mA = mC;
            mB = mD;
            mC = c;
            mD = e;
            return q;
          }
        }
      }
      mBits += 32;
    }
  }
}
