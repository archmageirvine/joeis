package irvine.oeis.a373;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373893 a(n) is the length of the simple continued fraction for the n-th alternating harmonic number.
 * @author Gregory Morse
 */
public class A373893 extends Sequence1 {

  private long mN = 0;
  private Q mSum = Q.ZERO;

  @Override
  public Z next() {
    ++mN;
    mSum = mSum.add(new Q((mN & 1) == 1 ? 1 : -1, mN));
    Z numerator = mSum.num();
    Z denominator = mSum.den();
    // The published program counts quotients after the first one.
    long length = -1;
    while (!denominator.isZero()) {
      final Z remainder = numerator.mod(denominator);
      numerator = denominator;
      denominator = remainder;
      ++length;
    }
    return Z.valueOf(length);
  }
}
