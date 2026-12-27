package irvine.oeis.a252;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A252995 Numbers n such that the n-th odd composite number is 3n.
 * @author Georg Fischer, Gregory Morse
 */
public class A252995 extends FiniteSequence {

  /** Construct the sequence. */
  public A252995() {
    super(1, FINITE, new Z[0]);
    // For x >= 2000, pi(x) < 1.25506*x/log(x) < x/6 (Rosser and Schoenfeld).
    final Fast prime = new Fast();
    int n = 0;
    for (int k = 3; k < 2000; k += 2) {
      if (!prime.isPrime(k) && 3 * ++n == k) {
        add(Z.valueOf(n));
      }
    }
  }
}
