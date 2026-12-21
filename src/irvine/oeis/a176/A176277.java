package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A176277 Sum over the odd entries of the rows in the triangle Worpitzky(n, k)*Harmonic(k) (A176276).
 * @author Gregory Morse
 */
public class A176277 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; k += 2) {
      sum = sum.add(A176276.entry(mN, k));
    }
    return sum;
  }
}
