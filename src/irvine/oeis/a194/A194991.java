package irvine.oeis.a194;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A194991 Primes whose squares are odious.
 * @author Gregory Morse
 */
public class A194991 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A194991() {
    super(1, p -> (p.square().bitCount() & 1) == 1);
  }
}
