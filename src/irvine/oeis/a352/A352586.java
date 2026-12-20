package irvine.oeis.a352;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a121.A121571;

/**
 * A352586 a(n) is the largest prime that is not the sum of n-th powers of distinct primes.
 * @author Georg Fischer
 */
public class A352586 extends LambdaSequence {

  /** Construct the sequence. */
  public A352586() {
    super(2, n -> {
      final Z gaps = A121571.gaps(Math.toIntExact(n));
      final Fast primes = new Fast();
      long p = primes.prevPrime(gaps.bitLength());
      while (!gaps.testBit((int) p)) {
        p = primes.prevPrime(p);
      }
      return Z.valueOf(p);
    });
  }
}
