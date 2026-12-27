package irvine.oeis.a348;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A348852 Numbers k such that the number of odd nonprimes &lt;= k is equal to the number of primes &lt;= k.
 * @author Georg Fischer, Gregory Morse
 */
public class A348852 extends FiniteSequence {

  /** Construct the sequence. */
  public A348852() {
    super(1, FINITE, new Z[0]);
    // At most 48 residues per 210 are coprime to 210, so pi(k) <= 48*(k/210+1)+4 < k/4 for k >= 2520.
    final Fast prime = new Fast();
    int balance = 0;
    for (int k = 1; k < 2520; ++k) {
      if (prime.isPrime(k)) {
        --balance;
      } else if ((k & 1) != 0) {
        ++balance;
      }
      if (balance == 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
