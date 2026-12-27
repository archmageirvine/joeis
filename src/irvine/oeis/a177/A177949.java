package irvine.oeis.a177;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A177949 First string of 43 consecutive composite numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A177949 extends FiniteSequence {

  /** Construct the sequence. */
  public A177949() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    long p = 2;
    while (prime.nextPrime(p) - p <= 43) {
      p = prime.nextPrime(p);
    }
    for (int k = 1; k <= 43; ++k) {
      add(Z.valueOf(p + k));
    }
  }
}
