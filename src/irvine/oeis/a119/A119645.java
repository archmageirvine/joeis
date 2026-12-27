package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A119645 Product of consecutive prime number of primes.
 * @author Gregory Morse
 */
public class A119645 extends Sequence1 {

  private final Sequence mSizes = new A000040();
  private final Sequence mPrimes = new A000040();

  @Override
  public Z next() {
    final int size = mSizes.next().intValueExact();
    Z product = Z.ONE;
    for (int k = 0; k < size; ++k) {
      product = product.multiply(mPrimes.next());
    }
    return product;
  }
}
