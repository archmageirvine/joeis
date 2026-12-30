package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328463 Transpose of square array A328464.
 * @author Gregory Morse
 */
public class A328463 extends Sequence1 {

  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    // Cancel the initial primorial before interpreting the odd part.
    final long odd = 2L * mK + 1;
    Z res = Z.ONE;
    for (int j = 62 - Long.numberOfLeadingZeros(odd); j >= 0; --j) {
      res = res.multiply(Functions.PRIME.z(mN - mK + j + 1)).add((odd >>> j) & 1);
    }
    return res;
  }
}
