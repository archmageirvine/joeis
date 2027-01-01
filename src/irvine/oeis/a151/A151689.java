package irvine.oeis.a151;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A151689 a(n) = sum_{k &gt;= 1} 2^wt(k) * binomial(wt(n+k),k).
 * @author Gregory Morse
 */
public class A151689 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // The Maple program weights by 2^k, not 2^wt(k).
    Z sum = Z.ZERO;
    for (int k = 1; k <= Long.SIZE - Long.numberOfLeadingZeros((long) mN + k); ++k) {
      sum = sum.add(Functions.BINOMIAL.z(Long.bitCount((long) mN + k), k).shiftLeft(k));
    }
    return sum;
  }
}
