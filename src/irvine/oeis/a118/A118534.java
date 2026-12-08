package irvine.oeis.a118;

import irvine.oeis.prime.PrimeGapLevelSequence;

/**
 * A118534 a(n) is the largest k such that prime(n+1) = prime(n) + (prime(n) mod k), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A118534 extends PrimeGapLevelSequence {

  /** Construct the sequence. */
  public A118534() {
    super(0);
  }
}
