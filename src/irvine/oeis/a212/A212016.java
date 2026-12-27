package irvine.oeis.a212;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A212016 Sums of the squares of two or more consecutive integers.
 * @author Gregory Morse
 */
public class A212016 extends Sequence1 {

  private Z mN = Z.ZERO;

  private boolean isSum(final Z n) {
    final Z sixN = n.multiply(6);
    for (final Z k : Jaguar.factor(sixN).divisorsSorted()) {
      if (k.isOne()) {
        continue;
      }
      // A run of length k starting at a has 12*n/k = k^2 - 1 + 3*(2*a+k-1)^2.
      final Z d = sixN.divide(k).multiply2().add(1).subtract(k.square());
      if (d.signum() < 0) {
        break;
      }
      final Z[] qr = d.divideAndRemainder(Z.THREE);
      if (qr[1].isZero() && qr[0].isSquare() && qr[0].isOdd() != k.isOdd()) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!isSum(mN));
    return mN;
  }
}
