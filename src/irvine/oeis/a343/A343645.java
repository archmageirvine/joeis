package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343645 a(n) is the product of the frequencies of each digit of n up to and including that digit.
 * @author Gregory Morse
 */
public class A343645 extends Sequence1 {

  private final long[] mCounts = new long[10];
  private long mN = 0;

  @Override
  public Z next() {
    Z product = Z.ONE;
    for (long n = ++mN; n != 0; n /= 10) {
      product = product.multiply(++mCounts[(int) (n % 10)]);
    }
    return product;
  }
}
