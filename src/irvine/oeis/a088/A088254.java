package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A088254 Primes p with property that if p = prime(k), if the product of all composite numbers between prime(k) and prime(k+1) is one less than a prime.
 * @author Gregory Morse
 */
public class A088254 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    Z product = Z.ONE;
    for (Z k = mTerms[mCix].add(1); k.compareTo(mTerms[(mCix + 1) & mMask]) < 0; k = k.add(1)) {
      product = product.multiply(k);
    }
    return product.add(1).isProbablePrime();
  }
}
