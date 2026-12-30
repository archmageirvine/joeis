package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.a083.A083029;

/**
 * A038379 Number of real {0,1} n X n matrices A such that M = A + A' has 2's on the main diagonal, 0's and 1's elsewhere and is positive semi-definite.
 * @author Gregory Morse
 */
public class A038379 extends A083029 {

  private int mOrder = 0;

  @Override
  public Z next() {
    // Each edge of the symmetric part can be oriented independently.
    ++mOrder;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mOrder * (mOrder - 1) / 2; ++k) {
      sum = sum.add(super.next().shiftLeft(k));
    }
    return sum;
  }
}
