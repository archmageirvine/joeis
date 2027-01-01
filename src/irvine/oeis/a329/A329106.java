package irvine.oeis.a329;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A329106 Primes containing at least one of the following digits: 4, 6, 8, or 9.
 * @author Gregory Morse
 */
public class A329106 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A329106() {
    super(1, p -> p.toString().chars().anyMatch(c -> c == '4' || c == '6' || c == '8' || c == '9'));
  }
}
