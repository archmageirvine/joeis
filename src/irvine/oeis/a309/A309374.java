package irvine.oeis.a309;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A309374 Numbers k such that k+j is prime for every j, where 1 &lt;= j &lt; k and gcd(j,k) = 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A309374 extends FiniteSequence {

  /** Construct the sequence. */
  public A309374() {
    super(1, FINITE, new Z[0]);
    // Hausman and Shapiro proved that k <= 12.
    final Fast prime = new Fast();
    for (int k = 2; k <= 12; ++k) {
      int j = 1;
      while (j < k && (Functions.GCD.i(j, k) != 1 || prime.isPrime(k + j))) {
        ++j;
      }
      if (j == k) {
        add(Z.valueOf(k));
      }
    }
  }
}
