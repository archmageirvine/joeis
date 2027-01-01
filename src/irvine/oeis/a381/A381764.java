package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a243.A243109;

/**
 * A381764 Nearest integer not equal to n with the same Hamming weight (number of 1 bits) as n.
 * @author Gregory Morse
 */
public class A381764 extends Sequence1 {

  private final A243109 mPrev = new A243109();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mN.isZero()) {
      mPrev.next();
    }
    mN = mN.add(1);
    final Z lo = mPrev.next();
    final Z hi = Functions.SWIZZLE.z(mN);
    return lo.equals(mN) || hi.subtract(mN).compareTo(mN.subtract(lo)) < 0 ? hi : lo;
  }
}
