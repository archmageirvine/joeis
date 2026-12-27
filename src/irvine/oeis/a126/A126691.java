package irvine.oeis.a126;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A126691 Prime numbers p such that 100-p is also a prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A126691 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param sum desired sum
   */
  protected A126691(final long sum) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (long p = 2; p < sum; p = prime.nextPrime(p)) {
      if (prime.isPrime(sum - p)) {
        add(Z.valueOf(p));
      }
    }
  }

  /** Construct the sequence. */
  public A126691() {
    this(100);
  }
}
