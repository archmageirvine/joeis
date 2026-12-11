package irvine.oeis.a346;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a249.A249270;

/**
 * A346801 Engel expansion of A249270 = lim_{n-&gt;oo} (1/n)*Sum_{k=1..n} smallest prime not dividing k.
 * @author Gregory Morse
 */
public class A346801 extends Sequence1 {
  private final CR mReal = new A249270().getCR();
  private Z mScale = Z.ONE;
  private Z mSubtract = Z.ZERO;
  private int mBits = 16;

  @Override
  public Z next() {
    while (true) {
      final Z unit = Z.ONE.shiftLeft(mBits);
      final Z approximation = mReal.getApprox(-mBits);
      final Z left = mScale.multiply(approximation.subtract(1)).subtract(mSubtract.shiftLeft(mBits));
      final Z right = left.add(mScale.multiply2());
      if (left.signum() > 0) {
        final Z q = unit.add(left).subtract(1).divide(left);
        if (q.equals(unit.add(right).subtract(1).divide(right))) {
          mScale = mScale.multiply(q);
          mSubtract = mSubtract.multiply(q).add(1);
          return q;
        }
      }
      mBits += 32;
    }
  }
}
