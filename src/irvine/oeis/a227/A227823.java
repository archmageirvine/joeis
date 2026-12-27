package irvine.oeis.a227;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A227823 Numbers n with property that each sum of any k-subsequence of digits of n with k&gt;=2 is prime.
 * @author Georg Fischer, Gregory Morse
 */
public class A227823 extends FiniteSequence {

  /** Construct the sequence. */
  public A227823() {
    super(1, FINITE, new Z[0]);
    // Two odd digits must both be 1, two even digits must be 0 and 2.
    // No four digits can satisfy the pair and triple conditions simultaneously.
    final Fast prime = new Fast();
    for (int n = 10; n < 1000; ++n) {
      final int a = n % 10;
      final int b = n / 10 % 10;
      final int c = n / 100;
      if (prime.isPrime(a + b) && (n < 100 || (prime.isPrime(a + c) && prime.isPrime(b + c) && prime.isPrime(a + b + c)))) {
        add(Z.valueOf(n));
      }
    }
  }
}
