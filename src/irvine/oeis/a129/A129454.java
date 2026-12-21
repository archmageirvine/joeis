package irvine.oeis.a129;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A129454 a(n) = Product{i=1..n-1} Product{j=1..n-1} Product{k=1..n-1} gcd(i,j,k).
 * @author Gregory Morse
 */
public class A129454 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private long mN = -2;

  @Override
  public Z next() {
    ++mN;
    Z prod = Z.ONE;
    // Each power q of p divides all three entries of floor(mN/q)^3 triples.
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      for (long count = mN / p; count > 0; count /= p) {
        prod = prod.multiply(Z.valueOf(p).pow(count * count * count));
      }
    }
    return prod;
  }
}
