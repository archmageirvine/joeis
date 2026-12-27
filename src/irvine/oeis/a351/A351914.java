package irvine.oeis.a351;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A351914 Numbers m such that the average of the prime numbers up to m is greater than or equal to m/2.
 * @author Georg Fischer, Gregory Morse
 */
public class A351914 extends FiniteSequence {

  /** Construct the sequence. */
  public A351914() {
    super(1, FINITE, new Z[0]);
    // Mandl's inequality excludes all m from the ninth prime onwards.
    final Fast prime = new Fast();
    int count = 0;
    int sum = 0;
    for (int k = 2; count < 9; ++k) {
      if (prime.isPrime(k)) {
        ++count;
        sum += k;
      }
      if (2 * sum >= k * count) {
        add(Z.valueOf(k));
      }
    }
  }
}
