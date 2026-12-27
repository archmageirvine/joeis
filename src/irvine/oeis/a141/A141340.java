package irvine.oeis.a141;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A141340 Positive integers n such that A061358(n) = #{primes p | n/2 &lt;= p &lt; n-1}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141340 extends FiniteSequence {

  /** Construct the sequence. */
  public A141340() {
    super(1, FINITE, new Z[0]);
    // Deshouillers et al., An upper bound in Goldbach's problem.
    final Fast prime = new Fast();
    for (int k = 1; k <= 210; ++k) {
      long p = prime.nextPrime((k - 1) / 2);
      while (p < k - 1 && prime.isPrime(k - p)) {
        p = prime.nextPrime(p);
      }
      if (p >= k - 1) {
        add(Z.valueOf(k));
      }
    }
  }
}
