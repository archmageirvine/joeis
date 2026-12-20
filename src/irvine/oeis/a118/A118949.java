package irvine.oeis.a118;

import java.math.BigInteger;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A118949 Numbers n such that 12345678901098765432*sum(k=1,n,10^(20k-19)) + 1 is prime.
 * @author Georg Fischer
 */
public class A118949 extends Sequence1 {

  private static final Z BLOCK = new Z("12345678901098765432");
  private static final Z SHIFT = Z.TEN.pow(20);
  private static final BigInteger SMALL_PRIMES = smallPrimes();
  private Z mPrefix = Z.ZERO;
  private long mN = 0;

  private static BigInteger smallPrimes() {
    final Fast prime = new Fast();
    BigInteger product = BigInteger.ONE;
    for (long p = 2; p < 50000; p = prime.nextPrime(p)) {
      product = product.multiply(BigInteger.valueOf(p));
    }
    return product;
  }

  @Override
  public Z next() {
    BigInteger candidate;
    do {
      ++mN;
      mPrefix = mPrefix.multiply(SHIFT).add(BLOCK);
      candidate = mPrefix.multiply(10).add(1).bigIntegerValue();
    } while (!candidate.gcd(SMALL_PRIMES).equals(BigInteger.ONE) || !candidate.isProbablePrime(100));
    return Z.valueOf(mN);
  }
}
