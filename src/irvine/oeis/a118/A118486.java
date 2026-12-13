package irvine.oeis.a118;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a115.A115627;

/**
 * A118486 a(n) is the smallest prime occurring in the prime factorization of n! to an odd power.
 * @author Gregory Morse
 */
public class A118486 extends LambdaSequence {

  private static final Fast PRIME = new Fast();

  private static Z least(final long n) {
    long p = 2;
    while ((A115627.valuation(n, p) & 1) == 0) {
      p = PRIME.nextPrime(p);
    }
    return Z.valueOf(p);
  }

  /** Construct the sequence. */
  public A118486() {
    super(2, A118486::least);
  }
}
