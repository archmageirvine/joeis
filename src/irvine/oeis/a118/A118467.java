package irvine.oeis.a118;

import irvine.oeis.prime.PrimeGapLevelSequence;

/**
 * A118467 Primes p = prime(i) of level (1,3), i.e., such that A118534(i) = prime(i-3).
 * @author Gregory Morse
 */
public class A118467 extends PrimeGapLevelSequence {

  /** Construct the sequence. */
  public A118467() {
    super(3);
  }
}
